package com.ecotrack.backend.validation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;


public class CoordinateDoubleValidator implements ConstraintValidator<CoordinateDoubleConstraint, Double> {

    @Override
    public void initialize(CoordinateDoubleConstraint constraintAnnotation) {
        ConstraintValidator.super.initialize(constraintAnnotation);
    }

    /**
     * Check if the value is valid
     * @param value
     * @param context
     * @return boolean
     */
    @Override
    public boolean isValid(Double value, ConstraintValidatorContext context) {

        // Check if the value is null
        if (value == null) {
            return false;
        }

        // Check if the value is between -180 and 180
        if (value < -180 || value > 180) {
            return false;
        }

        return true;
    }
}
