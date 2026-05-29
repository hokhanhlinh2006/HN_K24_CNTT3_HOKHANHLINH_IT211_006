package com.example.hackathon.validate;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class PriceValidator
        implements ConstraintValidator<ValidPrice, Double> {

    @Override
    public boolean isValid(
            Double value,
            ConstraintValidatorContext context) {

        if (value == null) {
            return false;
        }

        return value > 0;
    }
}