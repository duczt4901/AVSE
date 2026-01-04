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



// ================ Unique Keys ================
// -------- Staff Service --------
    UQ_STAFF__EMAIL                      (ConstraintType.UQ, "uq_staff__email", "Email"),
    UQ_STAFF__PHONE                      (ConstraintType.UQ, "uq_staff__phone", "Số điện thoại"),
    UQ_STAFF__FULLNAME_ENGLISHNAME       (ConstraintType.UQ, "uq_staff__full_name__english_name", "Tên # Name"),
    UQ_SPB__STAFF_ID__ROLE_ID__RESOURCE_TYPE_ID (
            ConstraintType.UQ,
            "uq_spb__staff_id__role_id__resource_type_id__resource_indexing",
            "phân quyền duy nhất"),

// -------- Academic Service --------
    UQ_SYLLABUS_ITEM__SYLLABUS_ID__ORDINAL  (ConstraintType.UQ, "uq_syllabus_item__syllabus_id__ordinal", "Đánh số chương ");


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

