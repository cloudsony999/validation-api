package com.example.payload;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class StartsWithAMITValidator implements ConstraintValidator<StartsWithAMIT,String> {

    @Override
    public boolean isValid(String value, ConstraintValidatorContext constraintValidatorContext) {
        return value!=null && value.startsWith("AMIT");
    }
}
