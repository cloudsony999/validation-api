package com.example.payload;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.*;


@Documented
@Constraint(validatedBy=StartsWithAMITValidator.class)
@Target({ElementType.FIELD})
@Retention(RetentionPolicy.RUNTIME)
public @interface StartsWithAMIT {
    String message() default "FIRSTNAME MUST START WITH 'AMIT'!!!";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}
