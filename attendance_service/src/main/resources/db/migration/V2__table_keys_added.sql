
-- PRIMARY KEY --
ALTER TABLE attendance.event                        ADD CONSTRAINT  pk_event                        PRIMARY KEY (id);
ALTER TABLE attendance.schedule_type                ADD CONSTRAINT  pk_schedule_type                PRIMARY KEY (id);
ALTER TABLE attendance.schedule                     ADD CONSTRAINT  pk_schedule                     PRIMARY KEY (id);
ALTER TABLE attendance.session_roll_status          ADD CONSTRAINT  pk_session_roll_status          PRIMARY KEY (id);
ALTER TABLE attendance.teacher_session_roll         ADD CONSTRAINT  pk_teacher_session_roll         PRIMARY KEY (id);
ALTER TABLE attendance.student_session_roll         ADD CONSTRAINT  pk_student_session_roll         PRIMARY KEY (id);
ALTER TABLE attendance.class_scheduling             ADD CONSTRAINT  pk_class_scheduling             PRIMARY KEY (id);
ALTER TABLE attendance.class_scheduling_carousel    ADD CONSTRAINT  pk_class_scheduling_carousel    PRIMARY KEY (class_section_id, class_scheduling_id);
ALTER TABLE attendance.class_section_status         ADD CONSTRAINT  pk_class_section_status         PRIMARY KEY (id);
ALTER TABLE attendance.class_section                ADD CONSTRAINT  pk_class_section                PRIMARY KEY (id);
ALTER TABLE attendance.session_status               ADD CONSTRAINT  pk_session_status               PRIMARY KEY (id);
ALTER TABLE attendance.session                      ADD CONSTRAINT  pk_session                      PRIMARY KEY (id);


-- FOREIGN KEY --
ALTER TABLE attendance.schedule
    ADD CONSTRAINT fk_schedule__schedule_type_id    FOREIGN KEY (schedule_type_id)  REFERENCES attendance.schedule_type (id),
    ADD CONSTRAINT fk_schedule__event_id            FOREIGN KEY (event_id)          REFERENCES attendance.event (id);

ALTER TABLE attendance.teacher_session_roll
    ADD CONSTRAINT fk_teacher_session_roll__session_id              FOREIGN KEY (session_id)                REFERENCES attendance.session (id),
    ADD CONSTRAINT fk_teacher_session_roll__session_roll_status_id  FOREIGN KEY (session_roll_status_id)    REFERENCES attendance.session_roll_status (id);

ALTER TABLE attendance.student_session_roll
    ADD CONSTRAINT fk_student_session_roll__session_id              FOREIGN KEY (session_id)                REFERENCES attendance.session (id),
    ADD CONSTRAINT fk_student_session_roll__makeup_session_id       FOREIGN KEY (makeup_session_id)         REFERENCES attendance.session (id),
    ADD CONSTRAINT fk_student_session_roll__session_roll_status_id  FOREIGN KEY (session_roll_status_id)    REFERENCES attendance.session_roll_status (id);

ALTER TABLE attendance.class_scheduling_carousel
    ADD CONSTRAINT fk_class_scheduling_carousel__class_section_id       FOREIGN KEY (class_section_id)      REFERENCES attendance.class_section (id),
    ADD CONSTRAINT fk_class_scheduling_carousel__class_scheduling_id    FOREIGN KEY (class_scheduling_id)   REFERENCES attendance.class_scheduling (id);

ALTER TABLE attendance.class_section
    ADD CONSTRAINT fk_class_section__class_section_status_id        FOREIGN KEY (class_section_status_id)   REFERENCES attendance.class_section_status (id);

ALTER TABLE attendance.session
    ADD CONSTRAINT fk_session__class_section_id                     FOREIGN KEY (class_section_id)          REFERENCES attendance.class_section (id),
    ADD CONSTRAINT fk_session__session_status_id                    FOREIGN KEY (session_status_id)         REFERENCES attendance.session_status (id),
    ADD CONSTRAINT fk_session__session_id                           FOREIGN KEY (makeup_session_id)         REFERENCES attendance.session (id),
    ADD CONSTRAINT fk_session__schedule_id                          FOREIGN KEY (schedule_id)               REFERENCES attendance.schedule (id);
