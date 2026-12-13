package com.fw.week11;

import org.springframework.validation.Errors;
import org.springframework.validation.Validator;

public class SignupFormValidator implements Validator {

  @Override
  public boolean supports(Class<?> clazz) {
    return SignupForm.class.isAssignableFrom(clazz);
  }

  @Override
  public void validate(Object target, Errors errors) {
    SignupForm signupForm = (SignupForm) target;
    if (signupForm.name == null || signupForm.name.isBlank()) {
      errors.rejectValue("name", "required");
    }

    if (signupForm.age == null) {
      errors.rejectValue("age", "required");
    } else if (signupForm.age < 14) {
      errors.rejectValue("age", "over14");
    }
  }
}
