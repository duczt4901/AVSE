
CREATE SCHEMA IF NOT EXISTS academic;

-- ==========================================
-- YEAR
-- ==========================================

CREATE TABLE academic.academic_year (
    id          INT NOT NULL,
    start_date  DATE,
    end_date    DATE
);

-- ==========================================
-- SEASON
-- ==========================================

CREATE TABLE academic.season (
    id              SERIAL      NOT NULL,
    display_name    VARCHAR(64) NOT NULL,
    start_date      DATE,
    end_date        DATE
);

-- ==========================================
-- TERM
-- ==========================================

CREATE TABLE academic.term (
    id                 UUID         NOT NULL,
    display_name       VARCHAR(64)  NOT NULL,
    expected_sessions  INT,
    season_id          SERIAL       NOT NULL,
    year_id            INT          NOT NULL
);

-- ==========================================
-- LEVEL
-- ==========================================

CREATE TABLE academic.level (
    id            VARCHAR(32)   NOT NULL,
    display_name  VARCHAR(64)   NOT NULL
);

-- ==========================================
-- SUB LEVEL
-- ==========================================

CREATE TABLE academic.sub_level (
    id            VARCHAR(32)   NOT NULL,
    display_name  VARCHAR(64)   NOT NULL,
    level_id      VARCHAR(32)   NOT NULL
);

-- ==========================================
-- COURSE
-- ==========================================

CREATE TABLE academic.course (
    id                      UUID            NOT NULL,
    display_name            VARCHAR(255)    NOT NULL,
    price                   INT             NOT NULL,
    target_session_count    INT             NOT NULL,
    sub_level_id            VARCHAR(32)     NOT NULL,
    learning_type           VARCHAR         NOT NULL
);

-- ==========================================
-- SYLLABUS
-- ==========================================

CREATE TABLE academic.syllabus (
    course_id   UUID            NOT NULL,
    title       VARCHAR(255)    NOT NULL,
    description VARCHAR(500),
    status      VARCHAR         NOT NULL
);

-- ==========================================
-- RESOURCE REFERENCES
-- ==========================================

CREATE TABLE academic.resource_ref (
    id              SERIAL          NOT NULL,
    display_name    VARCHAR(64)     NOT NULL,
    url             VARCHAR(255)    NOT NULL,
    resource_type   VARCHAR(32)     NOT NULL,
    metadata        JSONB
);

-- ==========================================
-- SYLLABUS ITEMS
-- ==========================================

CREATE TABLE academic.syllabus_item (
    id                  UUID            NOT NULL,
    display_name        VARCHAR(64)     NOT NULL,
    ordinal             INT             NOT NULL,
    syllabus_id         UUID            NOT NULL,
    resource_ref_id     SERIAL          NOT NULL,
    description         VARCHAR(500),
    objectives          VARCHAR(255)
);

-- ==========================================
-- ROOM
-- ==========================================

CREATE TABLE academic.room (
    id              VARCHAR(32)  NOT NULL,
    display_name    VARCHAR(128) NOT NULL,
    description     VARCHAR(255),
    status          VARCHAR,
    capacity        INT,
    location        VARCHAR(255)
);

-- ==========================================
-- PERIOD
-- ==========================================

CREATE TABLE academic.period (
    id           VARCHAR(32) NOT NULL,
    display_name VARCHAR(64) NOT NULL,
    start_time   TIME,
    end_time     TIME
);





