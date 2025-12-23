-- ==========================================
-- V1__Init_Staff_Domain.sql
-- Khởi tạo toàn bộ schema staff

-- Naming convention: snake_case
-- Tên bảng:            số nhiều            staff_profiles
-- Tên cột:             lowercase           staff_status

-- Tên cột enum:        lowercase
-- Giá trị enum:        UPPERCASE

-- Tên cột boolean:     is_ + lowercase     is_active

-- PRIMARY-KEY                                      id                                  staff.id
-- FOREIGN-KEY                                      <target_table>_id                   staff.status_id
-- CONSTRAINT [PRIMARY-KEY]                         pk_<table>                          pk_staff
-- CONSTRAINT [FOREIGN-KEY]                         fk_<table>__<column>                fk_staff__role_id
-- CONSTRAINT [INDEX]                               idx_<table>__<column>               idx_staff__email
-- CONSTRAINT [UNIQUE]                              uq_<table>__<column1>__<column2>    uq_staff_permission_binding__staff_id__role_id__resource_type_id
-- Double underscore '__': for TABLE & COLUMN separation
-- ==========================================

-- Schema
CREATE SCHEMA IF NOT EXISTS staff;

-- ==========================================
-- STAFF
-- ==========================================

CREATE TABLE staff.staff (
    id              UUID            NOT NULL,
    full_name       VARCHAR(64)     NOT NULL,
    english_name    VARCHAR(32)     NULL,
    email           VARCHAR(128)    NULL,
    phone           VARCHAR(12)     NOT NULL,
    birthday        DATE            NULL,
    gender          BOOLEAN         NULL,
    address         VARCHAR(255)    NULL,
    note            VARCHAR(1024)   NULL,
    status          VARCHAR(32)     NOT NULL
);

-- ==========================================
-- ROLE
-- ==========================================

CREATE TABLE staff.role (
    id              VARCHAR(32)     NOT NULL,
    display_name    VARCHAR(64)     NOT NULL,
    is_active          BOOLEAN      NOT NULL DEFAULT TRUE,
    is_system          BOOLEAN      NOT NULL DEFAULT FALSE
);

-- ==========================================
-- ACTIVITY
-- ==========================================

CREATE TABLE staff.activity (
    id              VARCHAR(32)     NOT NULL,
    display_name    VARCHAR(64)     NOT NULL,
    is_active       BOOLEAN         NOT NULL DEFAULT TRUE
);

-- ==========================================
-- ROLE_ACTIVITY
-- ==========================================

CREATE TABLE staff.role_activity (
    role_id     VARCHAR(32) NOT NULL,
    activity_id VARCHAR(32) NOT NULL
);

-- ==========================================
-- RESOURCE_TYPE
-- ==========================================

CREATE TABLE staff.resource_type (
    id              VARCHAR(32)     NOT NULL,
    display_name    VARCHAR(64)     NOT NULL,
    is_active       BOOLEAN         NOT NULL DEFAULT TRUE
);

-- ==========================================
-- STAFF_PERMISSION_BINDING
-- ==========================================

CREATE TABLE staff.staff_permission_binding (
    id                  UUID            NOT NULL,
    staff_id            UUID            NOT NULL,
    role_id             VARCHAR(32)     NOT NULL,
    resource_type_id    VARCHAR(32)     NOT NULL,
    resource_indexing   BIGINT          NOT NULL,
    valid_from          TIMESTAMPTZ,
    valid_to            TIMESTAMPTZ,
    is_active           BOOLEAN         NOT NULL DEFAULT TRUE
);

-- ==========================================
-- STAFF_PERMISSION_GLOBAL
-- ==========================================

CREATE TABLE staff.staff_permission_global (
    staff_id         UUID        NOT NULL,
    role_id          VARCHAR(32) NOT NULL
);
