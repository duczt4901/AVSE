package com.common.jpa;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.util.Arrays;

@Getter
@RequiredArgsConstructor
public enum ConstraintFactory {
// ================ Primary Keys ================
// -------- Staff Service --------
    PK_ACTIVITY         (ConstraintType.PK, "pk_activity",      "Chức năng"),
    PK_ROLE             (ConstraintType.PK, "pk_role",          "Vai trò"),
    PK_ROLE_ACTIVITY    (ConstraintType.PK, "pk_role_activity", "Khả năng tiếp cận chức năng"),

    PK_RESOURCE_TYPE    (ConstraintType.PK, "pk_resource_type", "Loại hình nghiệp vụ"),
    PK_SPB              (ConstraintType.PK, "pk_spb",           "Phân quyền quản lý"),
    PK_SPG              (ConstraintType.PK, "pk_spg",           "Phòng vụ"),

    PK_STAFF            (ConstraintType.PK, "pk_staff",         "Nhân sự"),

// -------- Academic Service --------
    PK_ACADEMIC_YEAR    (ConstraintType.PK, "pk_academic_year", "Năm học"),
    PK_SEASON           (ConstraintType.PK, "pk_season",        "Mùa học"),
    PK_TERM             (ConstraintType.PK, "pk_term",          "Kì học"),
    PK_PERIOD           (ConstraintType.PK, "pk_period",        "Ca học"),

    PK_COURSE           (ConstraintType.PK, "pk_course",        "Khóa học"),
    PK_SYLLABUS         (ConstraintType.PK, "pk_syllabus",      "Giáo trình"),
    PK_SYLLABUS_ITEM    (ConstraintType.PK, "pk_syllabus_item", "Chương"),
    PK_RESOURCE_REF     (ConstraintType.PK, "pk_resource_ref",  "Tài liệu"),

    PK_ROOM             (ConstraintType.PK, "pk_room",          "Phòng học"),
    PK_LEVEL            (ConstraintType.PK, "pk_level",         "Cấp"),
    PK_SUB_LEVEL        (ConstraintType.PK, "pk_sub_level",     "Trình độ"),

// -------- Student Service --------
    PK_GUARDIAN                 (ConstraintType.PK, "pk_guardian",                    "Người giám hộ"),
    PK_STUDENT_PROFILE          (ConstraintType.PK, "pk_student_profile",             "Hồ sơ học viên"),
    PK_CAMBRIDGE                (ConstraintType.PK, "pk_cambridge",                   "Cambridge"),
    PK_TERM_ENROLLMENT_STATUS   (ConstraintType.PK, "pk_term_enrollment_status_type", "Trạng thái ghi danh"),
    PK_TERM_ENROLLMENT          (ConstraintType.PK, "pk_term_enrollment",             "Ghi danh kỳ học"),
    PK_TICKET_TYPE              (ConstraintType.PK, "pk_ticket_type",                 "Loại vé/phiếu"),
    PK_DEFER_TICKET             (ConstraintType.PK, "pk_defer_ticket",                "Phiếu bảo lưu"),
    PK_TERM_ENROLLMENT_EVENT    (ConstraintType.PK, "pk_tee",                         "Lịch sử ghi danh"),





// ================ Foreign Keys ================
// -------- Staff Service --------
    FK_ROLE__ACTIVITY_ROLE       (ConstraintType.FK, "fk_role_activity__role_id",       "Khả năng sử dụng chức năng của vai trò"),
    FK_ROLE__ACTIVITY_ACTIVITY   (ConstraintType.FK, "fk_role_activity__activity_id",   "Vai trò có khả năng tiếp cận chức năng"),
    FK_SPG__STAFF                (ConstraintType.FK, "fk_spg__staff_id",                "Chức vụ"),
    FK_SPG__ROLE                 (ConstraintType.FK, "fk_spg__role_id",                 "Trách nhiệm nhân viên"),
    FK_SPB__STAFF                (ConstraintType.FK, "fk_spb__staff_id",                "Phân quyền nhân viên"),
    FK_SPB__ROLE                 (ConstraintType.FK, "fk_spb__role_id",                 "Vai trò phân quyền nhân viên"),
    FK_SPB__RESOURCE_TYPE        (ConstraintType.FK, "fk_spb__resource_type_id",        "Loại hình phân quyền nhân viên"),

// -------- Academic Service --------
    FK_TERM__SEASON_ID                  (ConstraintType.FK, "fk_term__season_id",               "Mùa của kì học"),
    FK_TERM__YEAR_ID                    (ConstraintType.FK, "fk_term__year_id",                 "Năm của kì học"),
    FK_SUB_LEVEL__LEVEL_ID              (ConstraintType.FK, "fk_sub_level__level_id",           "Cấp của trình độ"),
    FK_COURSE__SUB_LEVEL_ID             (ConstraintType.FK, "fk_course__sub_level_id",          "Trình độ của khóa học"),
    FK_SYLLABUS__COURSE_ID              (ConstraintType.FK, "fk_syllabus__course_id",           "Khóa học tương ứng của giáo trình"),
    FK_SYLLABUS_ITEM__SYLLABUS_ID       (ConstraintType.FK, "fk_syllabus_item__syllabus_id",    "Giáo trình của tương ứng của chương"),
    FK_SYLLABUS_ITEM__RESOURSE_REF_ID   (ConstraintType.FK, "fk_syllabus_item__resource_ref_id","Tài liệu tương ứng của chương"),

// -------- Student Service --------
    FK_STUDENT_PROFILE__GUARDIAN_ID          (ConstraintType.FK, "fk_student_profile__guardian_id",          "Hồ sơ học viên - Người giám hộ"),
    FK_CAMBRIDGE__STUDENT_PROFILE_ID         (ConstraintType.FK, "fk_cambridge__student_profile_id",         "Cambridge - Hồ sơ học viên"),

    FK_TERM_ENROLLMENT__STATUS_TYPE_ID       (ConstraintType.FK, "fk_term_enrollment__status_type_id",       "Ghi danh - Trạng thái"),
    FK_TERM_ENROLLMENT__STUDENT_PROFILE_ID   (ConstraintType.FK, "fk_term_enrollment__student_profile_id",   "Ghi danh - Học viên"),

    FK_DEFER_TICKET__TERM_ENROLLMENT_ID      (ConstraintType.FK, "fk_defer_ticket__term_enrollment_id",      "Phiếu bảo lưu - Ghi danh"),
    FK_DEFER_TICKET__TICKET_TYPE_ID          (ConstraintType.FK, "fk_defer_ticket__ticket_type_id",          "Phiếu bảo lưu - Loại vé/phiếu"),

    FK_TEE__TERM_ENROLLMENT_ID               (ConstraintType.FK, "fk_tee__term_enrollment_id",               "Lịch sử ghi danh - Ghi danh"),
    FK_TEE__FROM_STATUS_TYPE_ID              (ConstraintType.FK, "fk_tee__from_status_type_id",              "Lịch sử ghi danh - Trạng thái trước"),
    FK_TEE__TO_STATUS_TYPE_ID                (ConstraintType.FK, "fk_tee__to_status_type_id",                "Lịch sử ghi danh - Trạng thái sau"),
    FK_TEE__DEFER_TICKET_ID                  (ConstraintType.FK, "fk_tee__defer_ticket_id",                  "Lịch sử ghi danh - Phiếu bảo lưu"),
    FK_TEE__STAFF_ID                         (ConstraintType.FK, "fk_tee__staff_id",                         "Lịch sử ghi danh - Nhân sự"),



// ================ Unique Keys ================
// -------- Staff Service --------
    UQ_STAFF__EMAIL                                 (ConstraintType.UQ, "uq_staff__email",                                                  "Email"),
    UQ_STAFF__PHONE                                 (ConstraintType.UQ, "uq_staff__phone",                                                  "Số điện thoại"),
    UQ_STAFF__FULLNAME_ENGLISHNAME                  (ConstraintType.UQ, "uq_staff__full_name__english_name",                                "Tên # Name"),
    UQ_SPB__STAFF_ID__ROLE_ID__RESOURCE_TYPE_ID     (ConstraintType.UQ, "uq_spb__staff_id__role_id__resource_type_id__resource_indexing",   "phân quyền duy nhất"),

// -------- Academic Service --------
    UQ_SYLLABUS_ITEM__SYLLABUS_ID__ORDINAL  (ConstraintType.UQ, "uq_syllabus_item__syllabus_id__ordinal", "Đánh số chương "),

// -------- Student Service --------
    UQ_TICKET_TYPE__DISPLAY_NAME             (ConstraintType.UQ, "uq_ticket_type__display_name",                         "Tên loại vé/phiếu"),
    UQ_DEFER_TICKET__TERM_ENROLLMENT_ID      (ConstraintType.UQ, "uq_defer_ticket__term_enrollment_id",                  "Ghi danh chỉ có 1 phiếu bảo lưu"),
    UQ_TERM_ENROLLMENT__STUDENT_PROFILE__TERM(
            ConstraintType.UQ,
            "uq_term_enrollment__student_profile_id__term_id",
            "Học viên chỉ ghi danh 1 lần/kỳ"
    );


// ================ EOF ================
    private final ConstraintType type;
    private final String name;
    private final String displayName;

    public static ConstraintFactory fromName(String constraintName) {
        if (constraintName == null) return null;
        return Arrays.stream(values())
                .filter(c -> c.name.equalsIgnoreCase(constraintName))
                .findFirst()
                .orElse(null);
    }
}

