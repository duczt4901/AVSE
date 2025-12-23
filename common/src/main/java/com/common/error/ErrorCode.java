package com.common.error;

import lombok.Getter;
import org.springframework.http.HttpStatus;

@Getter
public enum ErrorCode {

    // 4xx - client / domain errors
    NOT_FOUND               (HttpStatus.NOT_FOUND,      "Không tồn tại"),
    BAD_REQUEST             (HttpStatus.BAD_REQUEST,    "Dữ liệu nhập không hợp lệ"),
    VALIDATION_FAILED       (HttpStatus.BAD_REQUEST,    "Dữ liệu nhập không hợp lệ"),
    CONFLICT                (HttpStatus.CONFLICT,       "Dữ liệu đã tồn tại"),
    UNAUTHORIZED            (HttpStatus.UNAUTHORIZED,   "Không có phép truy cập"),
    FORBIDDEN               (HttpStatus.FORBIDDEN,      "Truy cập bị cấm"),

    // 5xx - system / upstream errors
    UPSTREAM_UNAVAILABLE    (HttpStatus.SERVICE_UNAVAILABLE,"Upstream service unavailable"),
    UPSTREAM_BAD_RESPONSE   (HttpStatus.BAD_GATEWAY,    "Upstream bad response"),
    INTERNAL_ERROR          (HttpStatus.INTERNAL_SERVER_ERROR, "Lỗi hệ thống"),

    // DB / data errors
    DATA_INTEGRITY          (HttpStatus.BAD_REQUEST,    "Dữ liệu không hợp lệ, vui lòng kiểm tra lại"),
    DUPLICATE_KEY           (HttpStatus.CONFLICT,       "Dữ liệu đã tồn tại"),
    RELATION_IN_USE         (HttpStatus.BAD_REQUEST,    "Dữ liệu đang được dùng trong cá thể khác"),

    METHOD_NOT_ALLOWED      (HttpStatus.METHOD_NOT_ALLOWED, "Phương thức [mapping] không hợp lệ"),
    UNSUPPORTED_MEDIA_TYPE  (HttpStatus.UNSUPPORTED_MEDIA_TYPE,     "Phương thức [content] không hợp lệ"),
    UNIQUE_VIOLATION        (HttpStatus.CONFLICT,   "Vi phạm các khóa unique ");

    private final HttpStatus status;
    private final String defaultMessage;

    ErrorCode(HttpStatus status, String defaultMessage) {
        this.status = status;
        this.defaultMessage = defaultMessage;
    }
}

