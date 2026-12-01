package com.fw.week11;

import org.springframework.stereotype.Component;
import org.springframework.validation.Errors;
import org.springframework.validation.ValidationUtils;
import org.springframework.validation.Validator;

@Component
public class SignupFormValidator implements Validator {

    private static final int MIN_AGE = 14;

    @Override
    public boolean supports(Class<?> clazz) {
        return SignupForm.class.isAssignableFrom(clazz);
    }

    @Override
    public void validate(Object target, Errors errors) {
        ValidationUtils.rejectIfEmptyOrWhitespace(errors, "name", "required");

        // 타입 변환(typeMismatch)에 실패한 필드에는 검증 오류를 중복으로 등록하지 않는다.
        if (errors.hasFieldErrors("age")) {
            return;
        }

        Integer age = ((SignupForm) target).getAge();
        if (age == null) {
            errors.rejectValue("age", "required");
        } else if (age < MIN_AGE) {
            errors.rejectValue("age", "min", new Object[]{MIN_AGE}, null);
        }
    }
}
