-- Schema
CREATE SCHEMA IF NOT EXISTS attendance;

-- ==========================================
-- SCHEDULE_BLACKOUT_TYPE
-- ==========================================

CREATE TABLE attendance.schedule_blackout_type (
    id              VARCHAR(32) NOT NULL,
    display_name    VARCHAR(64) NOT NULL
);

-- ==========================================
-- SESSION_ROLL_STATUS
-- ==========================================

CREATE TABLE attendance.schedule_blackout (
    id                                  UUID NOT NULL,
    schedule_blackout_type_id           VARCHAR(32) NOT NULL,
    start_date                          DATE NOT NULL,
    end_date                            DATE NOT NULL,
    start_period                        INT,
    end_period                          INT,
    note                                TEXT
);

-- ==========================================
-- SESSION_ROLL_STATUS
-- ==========================================

CREATE TABLE attendance.session_roll_status (
    id              VARCHAR(32) NOT NULL,
    display_name    VARCHAR(64) NOT NULL
);

-- ==========================================
-- TEACHER_SESSION_ROLL
-- ==========================================

CREATE TABLE attendance.teacher_session_roll (
    id                                  UUID NOT NULL,
    session_roll_status_id              VARCHAR(32),
    staff_id                            UUID NOT NULL,
    session_id                          UUID NOT NULL,
    recorded_at                         DATE NOT NULL,
    note                                TEXT
);

-- ==========================================
-- STUDENT_SESSION_ROLL
-- ==========================================

CREATE TABLE attendance.student_session_roll (
    id                                  UUID NOT NULL,
    session_roll_status_id              VARCHAR(32),
    term_enrollment_id                  UUID NOT NULL,
    session_id                          UUID NOT NULL,
    makeup_session_id                   UUID,
    recorded_at                         DATE NOT NULL,
    syllabus_item_id                    UUID NOT NULL,
    defer_ticket_id                     INT,
    note                                TEXT
);

-- ==========================================
-- CLASS_SECTION_STATUS
-- ==========================================

CREATE TABLE attendance.class_section_status (
    id                                  VARCHAR(32) NOT NULL,
    display_name                        VARCHAR(64) NOT NULL
);

-- ==========================================
-- CLASS_SECTION
-- ==========================================

CREATE TABLE attendance.class_section (
    id                                  UUID NOT NULL,
    course_id                           UUID NOT NULL,
    sub_level_id                        INT NOT NULL,
    term_id                             UUID NOT NULL,
    room_id                             VARCHAR(32) NOT NULL,
    class_section_status_id             VARCHAR(32) NOT NULL,
    code                                VARCHAR(32) NOT NULL,
    name                                VARCHAR(64) NOT NULL,
    note                                TEXT
);

-- ==========================================
-- CLASS_PERIOD_BINDING
-- ==========================================

CREATE TABLE attendance.class_period_binding (
    id                                  UUID NOT NULL,
    class_section_id                    UUID NOT NULL,
    period_id                           INT NOT NULL,
    weekday_lu_id                       INT NOT NULL,
    ordinal_in_week                     INT NOT NULL
);

-- ==========================================
-- SESSION_STATUS
-- ==========================================

CREATE TABLE attendance.session_status (
    id              VARCHAR(32) NOT NULL,
    display_name    VARCHAR(64) NOT NULL
);

-- ==========================================
-- SESSION
-- ==========================================

CREATE TABLE attendance.session (
    id                                  UUID NOT NULL,
    makeup_session_id                   UUID,
    class_section_id                    UUID NOT NULL,
    room_id                             VARCHAR(32) NOT NULL,
    cancelled_by_schedule_blackout_id   UUID,
    session_status_id                   VARCHAR(32) NOT NULL,
    roll_call_locked                    BOOLEAN NOT NULL,
    roll_call_locked_at                 DATE,
    note                                TEXT
);



