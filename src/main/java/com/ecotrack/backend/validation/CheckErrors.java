package com.ecotrack.backend.validation;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validator;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Set;

@Component
@AllArgsConstructor
public class CheckErrors {

    public final Validator validator;

    /**
     * Check if the object is valid
     * @param dto
     * @return boolean
     */
    public boolean isValid(Object dto) {

        Set<ConstraintViolation<Object>> errors = validator.validate(dto);
        return errors.isEmpty();

    }

}
