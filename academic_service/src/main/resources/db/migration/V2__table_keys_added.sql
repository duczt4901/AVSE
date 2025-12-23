
-- PRIMARY KEY --
ALTER TABLE academic.academic_year  ADD CONSTRAINT pk_academic_year PRIMARY KEY (id);
ALTER TABLE academic.season         ADD CONSTRAINT pk_season        PRIMARY KEY (id);
ALTER TABLE academic.term           ADD CONSTRAINT pk_term          PRIMARY KEY (id);
ALTER TABLE academic.level          ADD CONSTRAINT pk_level         PRIMARY KEY (id);
ALTER TABLE academic.sub_level      ADD CONSTRAINT pk_sub_level     PRIMARY KEY (id);
ALTER TABLE academic.course         ADD CONSTRAINT pk_course        PRIMARY KEY (id);
ALTER TABLE academic.syllabus       ADD CONSTRAINT pk_syllabus      PRIMARY KEY (course_id);
ALTER TABLE academic.resource_ref   ADD CONSTRAINT pk_resource_ref  PRIMARY KEY (id);
ALTER TABLE academic.syllabus_item  ADD CONSTRAINT pk_syllabus_item PRIMARY KEY (id);
ALTER TABLE academic.room           ADD CONSTRAINT pk_room          PRIMARY KEY (id);
ALTER TABLE academic.period         ADD CONSTRAINT pk_period        PRIMARY KEY (id);


-- FOREIGN KEY --
ALTER TABLE academic.term
    ADD CONSTRAINT fk_term__season_id FOREIGN KEY (season_id) REFERENCES academic.season(id),
    ADD CONSTRAINT fk_term__year_id FOREIGN KEY (year_id) REFERENCES academic.academic_year(id);

ALTER TABLE academic.sub_level
    ADD CONSTRAINT fk_sub_level__level_id FOREIGN KEY (level_id) REFERENCES academic.level(id);

ALTER TABLE academic.course
    ADD CONSTRAINT fk_course__sub_level_id FOREIGN KEY (sub_level_id) REFERENCES academic.sub_level(id);

ALTER TABLE academic.syllabus
    ADD CONSTRAINT fk_syllabus__course_id FOREIGN KEY (course_id) REFERENCES academic.course(id);

ALTER TABLE academic.syllabus_item
    ADD CONSTRAINT fk_syllabus_item__syllabus_id FOREIGN KEY (syllabus_id) REFERENCES academic.syllabus(course_id),
    ADD CONSTRAINT fk_syllabus_item__resource_ref_id FOREIGN KEY (resource_ref_id) REFERENCES academic.resource_ref(id);


-- UNIQUE --
ALTER TABLE academic.syllabus_item
    ADD CONSTRAINT uq_syllabus_item__syllabus_id__ordinal UNIQUE(syllabus_id, ordinal);

ALTER TABLE academic.course
    ADD CONSTRAINT uq_course__sub_level_id__learning_type UNIQUE(sub_level_id, learning_type);