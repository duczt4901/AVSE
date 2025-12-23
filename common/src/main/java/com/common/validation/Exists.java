package com.common.validation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.*;

@Target({ElementType.FIELD, ElementType.PARAMETER})
@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = ExistsValidator.class)
@Documented
public @interface Exists {
    String message() default "NOT_FOUND";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};

    Class<?> repo(); // ex: StudentRepository.class
}

