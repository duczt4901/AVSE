
-- PRIMARY KEY --
ALTER TABLE staff.activity                  ADD CONSTRAINT pk_activity      PRIMARY KEY (id);
ALTER TABLE staff.role                      ADD CONSTRAINT pk_role          PRIMARY KEY (id);
ALTER TABLE staff.resource_type             ADD CONSTRAINT pk_resource_type PRIMARY KEY (id);
ALTER TABLE staff.staff                     ADD CONSTRAINT pk_staff         PRIMARY KEY (id);
ALTER TABLE staff.staff_permission_binding  ADD CONSTRAINT pk_spb           PRIMARY KEY (id);
ALTER TABLE staff.role_activity             ADD CONSTRAINT pk_role_activity PRIMARY KEY (role_id, activity_id);
ALTER TABLE staff.staff_permission_global   ADD CONSTRAINT pk_spg           PRIMARY KEY (role_id, staff_id);


-- FOREIGN KEY --
ALTER TABLE staff.role_activity
        ADD CONSTRAINT fk_role_activity__role_id        FOREIGN KEY (role_id)           REFERENCES staff.role (id),
        ADD CONSTRAINT fk_role_activity__activity_id    FOREIGN KEY (activity_id)       REFERENCES staff.activity (id);

ALTER TABLE staff.staff_permission_global
        ADD CONSTRAINT fk_spg__staff_id                 FOREIGN KEY (staff_id)          REFERENCES staff.staff (id),
        ADD CONSTRAINT fk_spg__role_id                  FOREIGN KEY (role_id)           REFERENCES staff.role (id);

ALTER TABLE staff.staff_permission_binding
        ADD CONSTRAINT fk_spb__staff_id                 FOREIGN KEY (staff_id)          REFERENCES staff.staff (id),
        ADD CONSTRAINT fk_spb__role_id                  FOREIGN KEY (role_id)           REFERENCES staff.role (id),
        ADD CONSTRAINT fk_spb__resource_type_id         FOREIGN KEY (resource_type_id)  REFERENCES staff.resource_type (id);


-- UNIQUE --
ALTER TABLE staff.staff
        ADD CONSTRAINT uq_staff__email                              UNIQUE (email),
        ADD CONSTRAINT uq_staff__phone                              UNIQUE (phone),
        ADD CONSTRAINT uq_staff__full_name__english_name            UNIQUE (full_name, english_name);

ALTER TABLE staff.staff_permission_binding
        ADD CONSTRAINT uq_spb__staff_id__role_id__resource_type_id__resource_indexing
            UNIQUE (staff_id, role_id, resource_type_id, resource_indexing);

