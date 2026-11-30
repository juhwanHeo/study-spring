package com.fw.week11;

import org.springframework.validation.Errors;
import org.springframework.validation.ValidationUtils;
import org.springframework.validation.Validator;

public class SignupFormValidator implements Validator {

    private static final int MIN_AGE = 14;

    @Override
    public boolean supports(Class<?> clazz) {
        return SignupForm.class.isAssignableFrom(clazz);
    }

    @Override
    public void validate(Object target, Errors errors) {
        SignupForm form = (SignupForm) target;

        ValidationUtils.rejectIfEmptyOrWhitespace(errors, "name", "required");

        if (errors.hasFieldErrors("age")) {
            return;
        }

        if (form.getAge() == null) {
            errors.rejectValue("age", "required");
        } else if (form.getAge() < MIN_AGE) {
            errors.rejectValue("age", "min", new Object[]{MIN_AGE}, null);
        }
    }
}
