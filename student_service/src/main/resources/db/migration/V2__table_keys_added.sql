-- PRIMARY KEY --
ALTER TABLE student.guardian                    ADD CONSTRAINT pk_guardian                      PRIMARY KEY (id);
ALTER TABLE student.student_profile             ADD CONSTRAINT pk_student_profile               PRIMARY KEY (id);
ALTER TABLE student.cambridge                   ADD CONSTRAINT pk_cambridge                     PRIMARY KEY (id);
ALTER TABLE student.term_enrollment_status_type ADD CONSTRAINT pk_term_enrollment_status_type   PRIMARY KEY (id);
ALTER TABLE student.term_enrollment             ADD CONSTRAINT pk_term_enrollment               PRIMARY KEY (id);
ALTER TABLE student.ticket_type                 ADD CONSTRAINT pk_ticket_type                   PRIMARY KEY (id);
ALTER TABLE student.defer_ticket                ADD CONSTRAINT pk_defer_ticket                  PRIMARY KEY (id);
ALTER TABLE student.term_enrollment_event       ADD CONSTRAINT pk_tee                           PRIMARY KEY (id);


-- FOREIGN KEY --
ALTER TABLE student.student_profile
    ADD CONSTRAINT fk_student_profile__guardian_id          FOREIGN KEY (guardian_id)                           REFERENCES student.guardian (id);

ALTER TABLE student.cambridge
    ADD CONSTRAINT fk_cambridge__student_profile_id         FOREIGN KEY (student_profile_id)                    REFERENCES student.student_profile (id);

ALTER TABLE student.term_enrollment
    ADD CONSTRAINT fk_term_enrollment__status_type_id       FOREIGN KEY (term_enrollment_status_type_id)        REFERENCES student.term_enrollment_status_type (id),
    ADD CONSTRAINT fk_term_enrollment__student_profile_id   FOREIGN KEY (student_profile_id)                    REFERENCES student.student_profile (id);

ALTER TABLE student.defer_ticket
    ADD CONSTRAINT fk_defer_ticket__term_enrollment_id      FOREIGN KEY (term_enrollment_id)                    REFERENCES student.term_enrollment (id),
    ADD CONSTRAINT fk_defer_ticket__ticket_type_id          FOREIGN KEY (ticket_type_id)                        REFERENCES student.ticket_type (id);

ALTER TABLE student.term_enrollment_event
    ADD CONSTRAINT fk_tee__term_enrollment_id               FOREIGN KEY (term_enrollment_id)                    REFERENCES student.term_enrollment (id),
    ADD CONSTRAINT fk_tee__from_status_type_id              FOREIGN KEY (from_term_enrollment_status_type_id)   REFERENCES student.term_enrollment_status_type (id),
    ADD CONSTRAINT fk_tee__to_status_type_id                FOREIGN KEY (to_term_enrollment_status_type_id)     REFERENCES student.term_enrollment_status_type (id),
    ADD CONSTRAINT fk_tee__defer_ticket_id                  FOREIGN KEY (defer_ticket_id)                       REFERENCES student.defer_ticket (id);


-- UNIQUE --
ALTER TABLE student.ticket_type     ADD CONSTRAINT uq_ticket_type__display_name                     UNIQUE (display_name);
ALTER TABLE student.defer_ticket    ADD CONSTRAINT uq_defer_ticket__term_enrollment_id              UNIQUE (term_enrollment_id);
ALTER TABLE student.term_enrollment ADD CONSTRAINT uq_term_enrollment__student_profile_id__term_id  UNIQUE (student_profile_id, term_id);

-- INDEX --
CREATE INDEX idx_tee__staff_id ON student.term_enrollment_event(staff_id);