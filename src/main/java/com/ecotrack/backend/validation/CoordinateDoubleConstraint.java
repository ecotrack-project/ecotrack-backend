package com.ecotrack.backend.validation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.*;

/**
 * Coordinate double constraint
 */
@Documented
@Constraint(validatedBy = CoordinateDoubleValidator.class)
@Target({ElementType.METHOD, ElementType.FIELD})
@Retention(RetentionPolicy.RUNTIME)
public @interface CoordinateDoubleConstraint {

    String message() default "Invalid coordinate";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};

}
