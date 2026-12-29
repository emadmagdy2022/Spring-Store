package com.spring_store.validation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

import java.util.Locale;

public class LowercaseValidator implements ConstraintValidator<Lowercase,String> {

    @Override
    public boolean isValid(String value, ConstraintValidatorContext context) {
        if (value ==null) return true;
        return value.equals(value.toLowerCase());
    }
}
