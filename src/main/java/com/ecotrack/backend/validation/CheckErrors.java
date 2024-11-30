package com.ecotrack.backend.validation;

import com.ecotrack.backend.rto.ErrorRTO;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validator;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;
import jakarta.validation.Validator;

import java.util.Set;

@Component
@AllArgsConstructor
public class CheckErrors {

    public final Validator validator;

    public ErrorRTO validate(Object dto) {

        Set<ConstraintViolation<Object>> errors = validator.validate(dto);
        if (!errors.isEmpty()) {
            return new ErrorRTO(errors.iterator().next().getMessage());
        }
        return null;

    }

}
