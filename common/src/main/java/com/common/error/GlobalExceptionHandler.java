package com.common.error; // dòng này nói: class này nằm trong “hộp” tên là com.common.error

import com.common.api.ApiResponse; // dùng kiểu ApiResponse của bạn để trả JSON
import com.common.api.CustomTypeName;
import com.common.jpa.ConstraintFactory; // dùng enum ConstraintFactory để dịch tên constraint DB ra message đẹp

import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.exc.InvalidFormatException; // lỗi parse JSON sai kiểu, do Jackson ném

import jakarta.annotation.Nullable;
import jakarta.servlet.http.HttpServletRequest; // để đọc thông tin request (URL, method...)
import jakarta.validation.ConstraintViolationException; // lỗi @Validated trên method / param

import lombok.extern.slf4j.Slf4j; // để dùng log.info/log.warn/log.error

import org.slf4j.MDC;
import org.springframework.dao.DataIntegrityViolationException; // lỗi do DB vi phạm ràng buộc (unique, FK, length...)
import org.springframework.http.*;
import org.springframework.http.converter.HttpMessageNotReadableException; // JSON body không đọc được (sai format,...)

//import org.springframework.security.access.AccessDeniedException; // lỗi không đủ quyền (403)
import org.springframework.web.HttpMediaTypeNotSupportedException; // lỗi Content-Type không hỗ trợ (415)
import org.springframework.web.HttpRequestMethodNotSupportedException; // lỗi dùng sai HTTP method (405)
import org.springframework.web.bind.MethodArgumentNotValidException; // lỗi @Valid trên @RequestBody
import org.springframework.web.bind.MissingPathVariableException; // thiếu biến trong path (/{id} mà không có)
import org.springframework.web.bind.MissingServletRequestParameterException; // thiếu query param (?page=...)
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException; // param ở URL sai kiểu (vd id=abc nhưng là Long)
import org.springframework.web.servlet.NoHandlerFoundException; // không tìm thấy endpoint (404)
import org.springframework.web.bind.annotation.ExceptionHandler; // annotation đánh dấu “hàm này dùng để bắt kiểu exception nào đó”
import org.springframework.web.bind.annotation.RestControllerAdvice; // đánh dấu “class này chuyên xử lý lỗi cho REST API”

import org.springframework.web.context.request.WebRequest; // interface đại diện cho request trong các method override
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;
// class cha có sẵn của Spring, đã biết cách xử lý nhiều lỗi HTTP nội bộ (405, 415, 404...), mình override lại để trả ApiResponse

import java.time.Instant; // dùng nếu cần timestamp riêng (dù ApiResponse đã có)
import java.time.OffsetDateTime;
import java.util.*;
import java.util.regex.Matcher; // dùng regex để tách giá trị vi phạm khỏi message DB
import java.util.regex.Pattern; // định nghĩa regex pattern
import java.util.stream.Collectors;

/**
 * =============================================================
 * GLOBAL EXCEPTION HANDLER
 * =============================================================
 *
 * Lớp này đứng trước cửa hệ thống.
 * Khi API xảy ra lỗi ở bất kỳ đâu:
 *   - bắt lỗi,
 *   - phân loại lỗi thuộc nhóm nào,
 *   - đóng gói thành 1 JSON đẹp – rõ ràng – có cấu trúc chuẩn,
 *   - trả về cho FE.
 *
 * Mục tiêu:
 *   - FE nhận response thống nhất → dễ xử lý UI.
 *   - Dev BE dễ debug → luôn có traceId.
 *   - Không bao giờ để stacktrace lộ ra ngoài → an toàn hệ thống.
 *
 * Lưu ý:
 * - Lớp này kế thừa ResponseEntityExceptionHandler để override
 *   các lỗi HTTP mặc định của Spring (400, 404, 405, 415,…)
 * - Các lỗi nghiệp vụ (business logic) sẽ dùng DomainException.
 * - Các lỗi từ database sẽ dùng ConstraintFactory để dịch tên
 *   constraint thành câu tiếng Việt dễ hiểu.
 */


@Slf4j                      // annotation của Lombok: tự tạo logger tên 'log'
@RestControllerAdvice       // nói với Spring: “đây là chỗ gom xử lý lỗi cho tất cả @RestController”
public class GlobalExceptionHandler extends ResponseEntityExceptionHandler {
    //  class kế thừa ResponseEntityExceptionHandler
    //  ↑ Lấy  các behavior mặc định, override lại 1 số method để trả về ApiResponse chuẩn


    /* =========================================================
       1. DOMAIN EXCEPTION (LỖI NGHIỆP VỤ)
       =========================================================

       Đây là lỗi mà chính BE chủ động tạo ra khi dữ liệu hoặc
       trạng thái không hợp lệ theo logic kinh doanh.

       Ví dụ:
         - Email đã tồn tại
         - Không thể xóa vì đang được tham chiếu

       FE cần dùng mã lỗi (code) để render UI phù hợp.
     */
    @ExceptionHandler(DomainException.class)
    public ResponseEntity<Object> handleDomain(DomainException ex, HttpServletRequest req) {
        log.warn("DomainException: code={}, path={}, meta={}, msg={}",
                ex.getErrorCode().name(),
                req.getRequestURI(),
                ex.getMeta(),
                ex.getMessage()
        );

        return buildErrorResponse(ex.getErrorCode(), ex.getMessage(), ex.getMeta());
    }



    /* =========================================================
       2. VALIDATION @Valid TRÊN REQUEST BODY
       =========================================================

       Khi DTO có annotation như:
         @NotBlank
         @Email
         @Size(min=...)

       và client gửi sai → Spring ném MethodArgumentNotValidException.

       Trả về:
         - danh sách field sai,
         - giá trị mà client gửi lên.
         - message lỗi của từng field cấu hình sẵn ở các lớp Dto Req - UpdateReq
           ↑ inject từ - ABC_service/src/main/resources/ValidationMessages.properties,

     */
    @Override
    protected ResponseEntity<Object> handleMethodArgumentNotValid(
            MethodArgumentNotValidException ex,
            HttpHeaders headers,
            HttpStatusCode status,
            WebRequest request
    ) {
        ErrorCode ec = ErrorCode.VALIDATION_FAILED;

        List<Map<String, Object>> fieldErrors = ex.getBindingResult()
                .getFieldErrors()
                .stream()
                .map(err -> {
                    Map<String, Object> item = new LinkedHashMap<>();
                    item.put("field", err.getField());
                    item.put("message", err.getDefaultMessage() != null ? err.getDefaultMessage() : "Invalid value");
                    item.put("rejectedValue", err.getRejectedValue());
                    item.put("code", err.getCode());
                    return item;
                })
                .toList();

        Map<String, Object> body = new LinkedHashMap<>();
        body.put("success", false);
        body.put("code", ec);
        body.put("message", "Dữ liệu không hợp lệ");
        body.put("meta", fieldErrors);
        body.put("timestamp", OffsetDateTime.now());

        return ResponseEntity.badRequest().body(body);
    }



    /* =========================================================
       3. VALIDATION TRÊN PARAMETER (ConstraintViolationException)
       =========================================================

       Dùng khi controller có:
         @RequestParam @Min(1)
         @PathVariable @Size(max=...)

       Vi phạm:
        - Method: /staff/{id}/detail
        - provided: /staff/detail

       FE cũng nhận lại danh sách field sai giống trường hợp @Valid.
     */
    @ExceptionHandler(ConstraintViolationException.class)
    public ResponseEntity<Object> handleConstraintViolation(ConstraintViolationException ex) {
        ErrorCode ec = ErrorCode.VALIDATION_FAILED;

        List<Map<String, Object>> fieldErrors = ex.getConstraintViolations()
                .stream()
                .map(v -> Map.of(
                        "field", v.getPropertyPath().toString(),
                        "message", v.getMessage(),
                        "rejectedValue", v.getInvalidValue()
                ))
                .toList();

        return buildErrorResponse(
                ec,
                ec.getDefaultMessage(),
                Map.of("fieldErrors", fieldErrors)
        );
    }



    /* =========================================================
       4. JSON SAI ĐỊNH DẠNG (HttpMessageNotReadableException)
       =========================================================

       Vi pham5:
         - sai format,
         - sai kiểu dữ liệu (vd: boolean = "abc"),
         - sai kiểu date,

       Phân tích lỗi từ Json để trả đúng field và kiểu dữ liệu.
     */
    @Override
    protected ResponseEntity<Object> handleHttpMessageNotReadable(
            HttpMessageNotReadableException ex,
            HttpHeaders headers,
            HttpStatusCode status,
            WebRequest request
    ) {
        Throwable cause = ex.getCause();
        ErrorCode ec = ErrorCode.BAD_REQUEST;

        if (cause instanceof InvalidFormatException ife) {
            String field = ife.getPath().stream()
                    .map(JsonMappingException.Reference::getFieldName)
                    .filter(Objects::nonNull)
                    .collect(Collectors.joining("."));

            Map<String, Object> typeError = Map.of(
                    "field", field,
                    "rejectedValue", ife.getValue(),
                    "expectedType", CustomTypeName.typeToVietnameseResolver(ife.getTargetType())
            );

            return buildErrorResponse(ec, ec.getDefaultMessage(), Map.of("typeErrors", List.of(typeError)));
        }

        return buildErrorResponse(ec, ex.getMessage(), null);
    }




    /* =========================================================
       5. SAI HTTP METHOD (405)
       =========================================================

       Ví dụ client gọi POST nhưng API chỉ hỗ trợ GET.

       FE được gợi ý danh sách method hợp lệ.
     */
    @Override
    protected ResponseEntity<Object> handleHttpRequestMethodNotSupported(
            HttpRequestMethodNotSupportedException ex,
            HttpHeaders headers,
            HttpStatusCode status,
            WebRequest request
    ) {
        ErrorCode ec = ErrorCode.METHOD_NOT_ALLOWED;

        return buildErrorResponse(
                ec,
                ec.getDefaultMessage(),
                Map.of(
                        "path", request.getContextPath(),
                        "provided", ex.getMethod(),
                        "supported", ex.getSupportedHttpMethods()
                )
        );
    }

    /* =========================================================
       6. SAI CONTENT-TYPE (415)
       =========================================================

       Ví dụ FE gửi Content-Type: text/plain
       nhưng API chỉ nhận application/json.
     */
    @Override
    protected ResponseEntity<Object> handleHttpMediaTypeNotSupported(
            HttpMediaTypeNotSupportedException ex,
            HttpHeaders headers,
            HttpStatusCode status,
            WebRequest request
    ) {
        ErrorCode ec = ErrorCode.UNSUPPORTED_MEDIA_TYPE;

        String provided = ex.getContentType() != null ? ex.getContentType().toString() : "null";

        List<String> supported = ex.getSupportedMediaTypes().stream()
                .map(MediaType::toString)
                .toList();

        return buildErrorResponse(
                ec,
                ec.getDefaultMessage(),
                Map.of("provided", provided, "supported", supported)
        );
    }



    /* =========================================================
       7. THIẾU QUERY PARAMETER (400)
       Ví dụ: bắt buộc ?page= mà client không gửi
       =========================================================
     */
    @Override
    protected ResponseEntity<Object> handleMissingServletRequestParameter(
            MissingServletRequestParameterException ex,
            HttpHeaders headers,
            HttpStatusCode status,
            WebRequest request
    ) {
        ErrorCode ec = ErrorCode.BAD_REQUEST;

        return buildErrorResponse(
                ec,
                "Thiếu tham số bắt buộc",
                Map.of("parameter", ex.getParameterName())
        );
    }



    /* =====================================================
       8. THIẾU PATH VARIABLE → 500/400
          Ví dụ: mapping /staff/{id}/detail mà không có id trong thực tế
       =====================================================
    */
    @Override
    protected ResponseEntity<Object> handleMissingPathVariable(
            MissingPathVariableException ex,
            HttpHeaders headers,
            HttpStatusCode status,
            WebRequest request
    ) {
        return buildErrorResponse(
                ErrorCode.BAD_REQUEST,
                "Thiếu biến đường dẫn",
                Map.of("variable", ex.getVariableName())
        );
    }



    /* =========================================================
       9. PARAM SAI KIỂU (400)
       =========================================================

       Ví dụ:
            GET /staff/abc
            nhưng id phải là UUID.
     */
    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity<Object> handleTypeMismatch(MethodArgumentTypeMismatchException ex) {
        ErrorCode ec = ErrorCode.BAD_REQUEST;

        String field = ex.getName();
        String provided = Objects.toString(ex.getValue(), "null");

        // Dùng custom resolver để đổi kiểu sang tiếng Việt
        String expectedType = ex.getRequiredType() != null
                ? CustomTypeName.typeToVietnameseResolver(ex.getRequiredType())
                : "Không xác định";

        Map<String, Object> typeError = Map.of(
                "field", field,
                "providedValue", provided,
                "expectedType", expectedType
        );

        Map<String, Object> meta = Map.of(
                "typeErrors", List.of(typeError)
        );

        return ResponseEntity
                .status(ec.getStatus())
                .body(ApiResponse.error(
                        ec.name(),
                        ec.getDefaultMessage(),
                        meta
                ));
    }


    /* =========================================================
       10. KHÔNG TÌM THẤY ENDPOINT (404)
       =========================================================
     */
    @Override
    protected ResponseEntity<Object> handleNoHandlerFoundException(
            NoHandlerFoundException ex,
            HttpHeaders headers,
            HttpStatusCode status,
            WebRequest request
    ) {
        return buildErrorResponse(
                ErrorCode.NOT_FOUND,
                "Không tìm thấy địa chỉ yêu cầu",
                Map.of("method", ex.getHttpMethod(), "path", ex.getRequestURL())
        );
    }



    // =====================================================
    // 11. LỖI DATABASE – DataIntegrityViolationException (UNIQUE, FK, LENGTH...)
    // =====================================================

    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<ApiResponse<Void>> handleDataIntegrity(DataIntegrityViolationException ex) {

        String constraintName = Objects.toString(extractConstraintName(ex), "null");
        String sqlState       = Objects.toString(extractSqlState(ex), "null");
        String detail         = Objects.toString(extractDetailMessage(ex), "null");

        String violatedValue;
        if ("null".equals(detail)) {
            violatedValue = "null";
        } else {
            try {
                violatedValue = Objects.toString(extractViolatedValue(detail), "null");
            } catch (Exception ignore) {
                violatedValue = "null";
            }
        }

        ConstraintFactory cf = ConstraintFactory.fromName(constraintName);

        // fallback theo sqlState nếu không map được constraint
        if (cf == null) {
            ErrorCode code = switch (sqlState) {
                case "23505" -> ErrorCode.UNIQUE_VIOLATION;
                case "23503" -> ErrorCode.RELATION_IN_USE;
                case "23502" -> ErrorCode.BAD_REQUEST;
                default      -> ErrorCode.CONFLICT;
            };

            return ResponseEntity
                    .status(code.getStatus())
                    .body(ApiResponse.error(
                            code.name(),
                            "Lỗi toàn vẹn dữ liệu",
                            Map.of(
                                    "constraint", constraintName,
                                    "sqlState", sqlState,
                                    "detail", detail
                            )
                    ));
        }

        ErrorCode code;
        String msg;

        boolean hasValue = !"null".equals(violatedValue);
        switch (cf.getType()) {
            case UQ -> {
                code = ErrorCode.UNIQUE_VIOLATION;
                msg = hasValue
                        ? "%s [%s] đã tồn tại".formatted(cf.getDisplayName(), violatedValue)
                        : "%s đã tồn tại".formatted(cf.getDisplayName());
            }
            case FK -> {
                code = ErrorCode.RELATION_IN_USE;
                msg = hasValue
                        ? "%s đang được tham chiếu (%s)".formatted(cf.getDisplayName(), violatedValue)
                        : "%s đang được tham chiếu".formatted(cf.getDisplayName());
            }
            default -> {
                code = ErrorCode.CONFLICT;
                msg = "Vi phạm ràng buộc %s".formatted(cf.getDisplayName());
            }
        }

        return ResponseEntity
                .status(code.getStatus())
                .body(ApiResponse.error(
                        code.name(),
                        msg,
                        Map.of(
                                "constraint", constraintName,
                                "sqlState", sqlState,
                                "value", violatedValue
                        )
                ));
    }



    // =====================================================
    // 12. LỖI SECURITY – KHÔNG ĐỦ QUYỀN (403)
    // =====================================================

//    @ExceptionHandler(AccessDeniedException.class)
//    public ResponseEntity<ApiResponse<Void>> handleAccessDenied(
//            AccessDeniedException ex,
//            HttpServletRequest req
//    ) {
//        ErrorCode ec = ErrorCode.ACCESS_DENIED; // cần thêm enum này nếu chưa có
//
//        log.warn("AccessDenied: path={}, msg={}", req.getRequestURI(), ex.getMessage());
//
//        return ResponseEntity
//                .status(ec.getStatus()) // 403
//                .body(ApiResponse.error(
//                        ec.name(),
//                        ec.getDefaultMessage() // vd: "Bạn không có quyền thực hiện hành động này"
//                ));
//    }

    /* =========================================================
       99. LỖI KHÔNG XÁC ĐỊNH (500)
       =========================================================

       Đây là “lưới an toàn” cuối cùng.
       Bất kỳ lỗi gì lọt qua tất cả handler trên đều rơi vào đây.

       KHÔNG trả lỗi hệ thống cho FE, chỉ log và thông báo hỏng.
     */
    @ExceptionHandler(Exception.class)
    public ResponseEntity<Object> handleUnexpected(Exception ex, HttpServletRequest req) {
        log.error("Unhandled exception: path={}, msg={}", req.getRequestURI(), ex.getMessage(), ex);

        return buildErrorResponse(
                ErrorCode.INTERNAL_ERROR,
                "Lỗi hệ thống. Vui lòng thử lại sau.",
                null
        );
    }


    /* =========================================================
        CÁC HÀM PHỤ TRỢ CHUYÊN DỤNG CHO LỖI DATABASE
       =========================================================
     */

    /* Truy vết nguyên nhân để tìm tên constraint bị lỗi */
    private String extractConstraintName(DataIntegrityViolationException ex) {
        // Hàm này đi lần theo “chuỗi nguyên nhân” (cause) để tìm tên constraint của Postgres/Hibernate
        Throwable cause = ex.getCause();
        while (cause != null) {
            // Nếu lỗi là của Hibernate
            if (cause instanceof org.hibernate.exception.ConstraintViolationException hce) {
                return hce.getConstraintName(); // trả về tên constraint
            }
            // Nếu lỗi là PSQLException của driver Postgres
            if (cause instanceof org.postgresql.util.PSQLException pgEx) {
                var serverErr = pgEx.getServerErrorMessage();
                if (serverErr != null) {
                    return serverErr.getConstraint(); // trả về tên constraint
                }
            }
            // nếu chưa tìm thấy, đi sâu thêm 1 level
            cause = cause.getCause();
        }
        return null; // nếu vẫn không có thì trả null
    }

    /* Lấy tìm mã SQLSTATE (5 ký tự, SQLSTATE 23505 / 23503 / ... ) từ chuỗi nguyên nhân */
    private String extractSqlState(DataIntegrityViolationException ex) {
        Throwable cause = ex.getCause();
        while (cause != null) {
            if (cause instanceof org.hibernate.exception.ConstraintViolationException hce) {
                var sqlException = hce.getSQLException();
                if (sqlException != null && sqlException.getSQLState() != null) {
                    return sqlException.getSQLState();
                }
            }
            if (cause instanceof org.postgresql.util.PSQLException pgEx) {
                return pgEx.getSQLState(); // trả về 23505, 23503,...
            }
            if (cause instanceof java.sql.SQLException sqlEx) {
                return sqlEx.getSQLState();
            }
            cause = cause.getCause();
        }
        return null;
    }

    /* Lấy message chi tiết từ Postgres */
    private String extractDetailMessage(DataIntegrityViolationException ex) {
        // Hàm này lấy message chi tiết tách giá trị vi phạm
        Throwable root = ex.getRootCause();
        if (root != null) {
            return root.getMessage();
        }
        return null;
    }

    /* Trích giá trị bị vi phạm từ message PG */
    private String extractViolatedValue(String detailMessage) {
        // Hàm này dùng regex tìm đoạn “=(...)” trong message DB để lấy giá trị vi phạm
        if (detailMessage == null) return null;

        Pattern pattern = Pattern.compile("=\\((.*?)\\)"); // ví dụ: detail "... Key (email)=(abc@xyz) already exists."
        Matcher matcher = pattern.matcher(detailMessage);

        if (matcher.find()) {
            return matcher.group(1); // trả về phần trong ngoặc: "abc@xyz"
        }
        return null;
    }

    /* =========================================================
        BUILDER TRẢ RESPONSE CHUẨN
       =========================================================

       Hàm dùng chung cho toàn bộ handler → đảm bảo mọi lỗi đều có
       response format thống nhất.
     */
    private ResponseEntity<Object> buildErrorResponse(
            ErrorCode code,
            String message,
            Map<String, Object> meta
    ) {
        Map<String, Object> m = new HashMap<>();
        if (meta != null) m.putAll(meta);
        m.put("traceId", MDC.get("correlationId"));

        return ResponseEntity
                .status(code.getStatus())
                .body(ApiResponse.error(code.name(), message, m));
    }
}
