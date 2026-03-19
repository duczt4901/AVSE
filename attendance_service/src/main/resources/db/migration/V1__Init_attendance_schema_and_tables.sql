-- Schema
CREATE SCHEMA IF NOT EXISTS attendance;

-- ==========================================
-- SCHEDULE_BLACKOUT_TYPE
-- ==========================================

CREATE TABLE attendance.schedule_type (
    id              VARCHAR(32) NOT NULL,
    display_name    VARCHAR(64) NOT NULL
);

CREATE TABLE attendance.event(
    id              SERIAL NOT NULL,
    start_date      DATE,
    end_date        DATE,
    start_period    INT,
    end_period      INT,
    is_annually     BOOLEAN NOT NULL,
    note            TEXT
);

-- ==========================================
-- SESSION_ROLL_STATUS
-- ==========================================

CREATE TABLE attendance.schedule (
    id                                  UUID NOT NULL,
    schedule_type_id                    VARCHAR(32) NOT NULL,
    at_date                             DATE NOT NULL,
    at_term                             UUID NOT NULL,
    at_period                           INT NOT NULL,
    event_id                            INT,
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
-- CLASS_SCHEDULING
-- ==========================================

CREATE TABLE attendance.class_scheduling (
    id                                  SERIAL NOT NULL,
    period_id                           INT NOT NULL,
    weekday_lu_id                       INT NOT NULL
);

-- ==========================================
-- CLASS_SCHEDULING_CAROUSEL
-- ==========================================

CREATE TABLE attendance.class_scheduling_carousel (
    class_section_id                    UUID NOT NULL,
    class_scheduling_id                 INT NOT NULL,
    ordinal_in_week                     SMALLINT NOT NULL
);

-- ==========================================
-- CLASS_SECTION
-- ==========================================

CREATE TABLE attendance.class_section (
    id                                  UUID NOT NULL,
    course_id                           UUID NOT NULL,
    term_id                             UUID NOT NULL,
    sub_level_id                        VARCHAR(32) NOT NULL,
    room_id                             VARCHAR(32) NOT NULL,
    class_section_status_id             VARCHAR(32) NOT NULL,
    code                                VARCHAR(32) NOT NULL,
    name                                VARCHAR(64) NOT NULL,
    note                                TEXT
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
    schedule_id                         UUID,
    session_status_id                   VARCHAR(32) NOT NULL,
    syllabus_item_id                    UUID NOT NULL,
    roll_call_locked                    BOOLEAN NOT NULL,
    roll_call_locked_at                 DATE,
    note                                TEXT
);



