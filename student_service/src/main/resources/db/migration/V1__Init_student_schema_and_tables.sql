-- Schema
CREATE SCHEMA IF NOT EXISTS student;

-- ==========================================
-- STUDENT_PROFILE
-- ==========================================

CREATE TABLE student.student_profile (
    id              UUID            NOT NULL,
    full_name       TEXT            NOT NULL,
    english_name    TEXT            NULL,
    gender          BOOLEAN         NULL,
    sublevel_id     VARCHAR(32)     NULL,
    joined_date     TIMESTAMPTZ     NOT NULL,
    birthday        TIMESTAMPTZ     NULL,
    guardian_id     UUID            NULL,
    note            TEXT            NULL
);

-- ==========================================
-- GUARDIAN
-- ==========================================

CREATE TABLE student.guardian (
    id              UUID            NOT NULL,
    full_name       TEXT            NOT NULL,
    phone           INT             NULL,
    gender          BOOLEAN         NULL,
    type            VARCHAR(32)     NULL,
    note            TEXT            NULL
);

-- ==========================================
-- CAMBRIDGE
-- ==========================================

CREATE TABLE student.cambridge (
    id                  SERIAL          NOT NULL,
    student_profile_id  UUID            NULL,
    registered_date     DATE            NULL,
    exam_date           DATE            NULL,
    shield              BIGINT          NULL,
    note                TEXT            NULL
);

-- ==========================================
-- TERM_ENROLLMENT_STATUS_TYPE
-- ==========================================

CREATE TABLE student.term_enrollment_status_type (
    id              VARCHAR(32)         NOT NULL,
    display_name    VARCHAR(64)         NOT NULL
);

-- ==========================================
-- TERM_ENROLLMENT
-- ==========================================

CREATE TABLE student.term_enrollment (
    id                                  UUID            NOT NULL,
    term_enrollment_status_type_id      VARCHAR(32)     NOT NULL,
    student_profile_id                  UUID            NULL,
    term_id                             UUID            NULL,
    class_id                            UUID            NULL,
    subscription_id                     UUID            NULL,
    created_at                          TIMESTAMPTZ     NULL,
    activated_at                        TIMESTAMPTZ     NULL,
    completed_at                        DATE            NULL,
    note                                TEXT            NULL
);

-- ==========================================
-- TICKET_TYPE
-- ==========================================

CREATE TABLE student.ticket_type (
    id                  VARCHAR(32)     NOT NULL,
    display_name        VARCHAR(64)     NOT NULL,
    max_absent_count    INT             NOT NULL,
    description         TEXT            NULL
);

-- ==========================================
-- DEFER_TICKET
-- ==========================================

CREATE TABLE student.defer_ticket (
    id                   SERIAL          NOT NULL,
    term_enrollment_id   UUID            NULL,
    ticket_type_id       VARCHAR(32)     NULL,
    request_date         TIMESTAMPTZ     NULL,
    expected_return_date TIMESTAMPTZ     NULL,
    actual_return_date   TIMESTAMPTZ     NULL,
    handle_by            UUID            NULL,
    finalize_at          TIMESTAMPTZ     NULL,
    final_decision       VARCHAR(32)     NULL,
    approved_by          UUID            NULL,
    note                 TEXT            NULL
);

-- ==========================================
-- TERM_ENROLLMENT_EVENT
-- ==========================================

CREATE TABLE student.term_enrollment_event (
    id                                  UUID            NOT NULL,
    term_enrollment_id                  UUID            NULL,
    from_term_enrollment_status_type_id VARCHAR(32)     NULL,
    to_term_enrollment_status_type_id   VARCHAR(32)     NOT NULL,
    event_at_session_ordinal            TIMESTAMPTZ     NULL,
    staff_id                            UUID            NULL,
    defer_ticket_id                     INT             NULL,
    note                                TEXT            NULL
);
