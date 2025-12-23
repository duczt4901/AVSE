package com.common.jpa;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.util.Arrays;

@Getter
@RequiredArgsConstructor
public enum ConstraintFactory {

    PK_ACTIVITY         (ConstraintType.PK, "pk_activity",      "Chức năng"),
    PK_ROLE             (ConstraintType.PK, "pk_role",          "Vai trò"),
    PK_RESOURCE_TYPE    (ConstraintType.PK, "pk_resource_type", "Loại hình nghiệp vụ"),
    PK_STAFF            (ConstraintType.PK, "pk_staff",         "Nhân sự"),
    PK_SPB              (ConstraintType.PK, "pk_spb",           "Phân quyền quản lý"),
    PK_ROLE_ACTIVITY    (ConstraintType.PK, "pk_role_activity", "Khả năng tiếp cận chức năng"),
    PK_SPG              (ConstraintType.PK, "pk_spg",           "Phòng vụ"),

    FK_ROLE__ACTIVITY_ROLE       (ConstraintType.FK, "fk_role_activity__role_id",       "Khả năng sử dụng chức năng của vai trò"),
    FK_ROLE__ACTIVITY_ACTIVITY   (ConstraintType.FK, "fk_role_activity__activity_id",   "Vai trò có khả năng tiếp cận chức năng"),
    FK_SPG__STAFF                (ConstraintType.FK, "fk_spg__staff_id",                "Chức vụ"),
    FK_SPG__ROLE                 (ConstraintType.FK, "fk_spg__role_id",                 "Trách nhiệm nhân viên"),
    FK_SPB__STAFF                (ConstraintType.FK, "fk_spb__staff_id",                "Phân quyền nhân viên"),
    FK_SPB__ROLE                 (ConstraintType.FK, "fk_spb__role_id",                 "Vai trò phân quyền nhân viên"),
    FK_SPB__RESOURCE_TYPE        (ConstraintType.FK, "fk_spb__resource_type_id",        "Loại hình phân quyền nhân viên"),

    UQ_STAFF__EMAIL                      (ConstraintType.UQ, "uq_staff__email", "Email"),
    UQ_STAFF__PHONE                      (ConstraintType.UQ, "uq_staff__phone", "Số điện thoại"),
    UQ_STAFF__FULLNAME_ENGLISHNAME       (ConstraintType.UQ, "uq_staff__full_name__english_name", "Tên # Name"),
    UQ_SPB__STAFF_ID__ROLE_ID__RESOURCE_TYPE_ID (
            ConstraintType.UQ,
            "uq_spb__staff_id__role_id__resource_type_id__resource_indexing",
            "phân quyền duy nhất");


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

