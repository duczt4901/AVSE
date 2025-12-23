package com.common.validation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.data.jpa.repository.JpaRepository;

public class ExistsValidator implements ConstraintValidator<Exists, Object> {

    @Autowired
    private ApplicationContext ctx;

    private JpaRepository<Object, Object> repo;

    @Override
    @SuppressWarnings("unchecked")
    public void initialize(Exists ann) {
        this.repo = (JpaRepository<Object, Object>) ctx.getBean(ann.repo());
    }

    @Override
    public boolean isValid(Object id, ConstraintValidatorContext c) {
        if (id == null) return false;
        return repo.existsById(id);
    }
}
