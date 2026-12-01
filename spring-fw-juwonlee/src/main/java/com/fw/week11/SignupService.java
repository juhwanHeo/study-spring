package com.fw.week11;

import java.util.Arrays;
import java.util.Locale;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.MutablePropertyValues;
import org.springframework.context.MessageSource;
import org.springframework.stereotype.Service;
import org.springframework.validation.BindingResult;
import org.springframework.validation.DataBinder;
import org.springframework.validation.FieldError;

@Slf4j
@Service
@RequiredArgsConstructor
public class SignupService {

    private final SignupFormValidator signupFormValidator;
    private final MessageSource messageSource;

    public void signup(String name, String age) {
        MutablePropertyValues propertyValues = new MutablePropertyValues();
        propertyValues.add("name", name);
        propertyValues.add("age", age);

        SignupForm form = new SignupForm();
        DataBinder binder = new DataBinder(form, "signupForm");
        binder.addValidators(signupFormValidator);
        binder.bind(propertyValues);
        binder.validate();

        BindingResult result = binder.getBindingResult();
        log.info("===== 회원가입 입력: name=\"{}\", age=\"{}\" =====", name, age);
        log.info("바인딩된 객체: name={}, age={}", form.getName(), form.getAge());
        log.info("전체 오류 개수: {}", result.getErrorCount());
        for (FieldError error : result.getFieldErrors()) {
            log.info("필드: {}, 오류 코드: {}, 메시지: {}",
                    error.getField(),
                    Arrays.toString(error.getCodes()),
                    messageSource.getMessage(error, Locale.KOREA));
        }
    }
}
