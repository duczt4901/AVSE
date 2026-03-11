
-- PRIMARY KEY --
ALTER TABLE attendance.schedule_blackout_type   ADD CONSTRAINT  pk_schedule_blackout_type   PRIMARY KEY (id);
ALTER TABLE attendance.schedule_blackout        ADD CONSTRAINT  pk_schedule_blackout        PRIMARY KEY (id);
ALTER TABLE attendance.session_roll_status      ADD CONSTRAINT  pk_session_roll_status      PRIMARY KEY (id);
ALTER TABLE attendance.teacher_session_roll     ADD CONSTRAINT  pk_teacher_session_roll     PRIMARY KEY (id);
ALTER TABLE attendance.student_session_roll     ADD CONSTRAINT  pk_student_session_roll     PRIMARY KEY (id);
ALTER TABLE attendance.class_period_binding     ADD CONSTRAINT  pk_class_period_binding     PRIMARY KEY (id);
ALTER TABLE attendance.class_section_status     ADD CONSTRAINT  pk_class_section_status     PRIMARY KEY (id);
ALTER TABLE attendance.class_section            ADD CONSTRAINT  pk_class_section            PRIMARY KEY (id);
ALTER TABLE attendance.session_status           ADD CONSTRAINT  pk_session_status           PRIMARY KEY (id);
ALTER TABLE attendance.session                  ADD CONSTRAINT  pk_session                  PRIMARY KEY (id);


-- FOREIGN KEY --
ALTER TABLE attendance.schedule_blackout
    ADD CONSTRAINT fk_schedule_blackout__schedule_blackout_type_id  FOREIGN KEY (schedule_blackout_type_id) REFERENCES attendance.schedule_blackout_type (id);

ALTER TABLE attendance.teacher_session_roll
    ADD CONSTRAINT fk_teacher_session_roll__session_id              FOREIGN KEY (session_id)                REFERENCES attendance.session (id),
    ADD CONSTRAINT fk_teacher_session_roll__session_roll_status_id  FOREIGN KEY (session_roll_status_id)    REFERENCES attendance.session_roll_status (id);

ALTER TABLE attendance.student_session_roll
    ADD CONSTRAINT fk_student_session_roll__session_id              FOREIGN KEY (session_id)                REFERENCES attendance.session (id),
    ADD CONSTRAINT fk_student_session_roll__session_roll_status_id  FOREIGN KEY (session_roll_status_id)    REFERENCES attendance.session_roll_status (id),
    ADD CONSTRAINT fk_student_session_roll__makeup_session_id       FOREIGN KEY (makeup_session_id)         REFERENCES attendance.session (id);

ALTER TABLE attendance.class_section
    ADD CONSTRAINT fk_class_section__class_section_status_id        FOREIGN KEY (class_section_status_id)   REFERENCES attendance.class_section_status (id);

ALTER TABLE attendance.class_period_binding
    ADD CONSTRAINT fk_class_period_binding__class_section_id        FOREIGN KEY (class_section_id)                  REFERENCES attendance.class_section (id);

ALTER TABLE attendance.session
    ADD CONSTRAINT fk_session__class_section_id                     FOREIGN KEY (class_section_id)          REFERENCES attendance.class_section (id),
    ADD CONSTRAINT fk_session__session_status_id                    FOREIGN KEY (session_status_id)         REFERENCES attendance.session_status (id),
    ADD CONSTRAINT fk_session__session_id                           FOREIGN KEY (makeup_session_id)         REFERENCES attendance.session (id),
    ADD CONSTRAINT fk_session__schedule_blackout                    FOREIGN KEY (cancelled_by_schedule_blackout_id) REFERENCES attendance.schedule_blackout (id);
