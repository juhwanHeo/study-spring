package com.fw.week11;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.MutablePropertyValues;
import org.springframework.context.MessageSource;
import org.springframework.context.support.ResourceBundleMessageSource;
import org.springframework.validation.BindingResult;
import org.springframework.validation.DataBinder;
import org.springframework.validation.FieldError;

import java.util.Arrays;
import java.util.Locale;

@Slf4j
public class Week11SignupMain {

    public static void main(String[] args) {
        MessageSource messageSource = createMessageSource();

        run(messageSource, "STEP 1", "정상 입력", "홍길동", "20");
        run(messageSource, "STEP 2", "검증 실패", " ", "13");
        run(messageSource, "STEP 3", "타입 변환 실패", "홍길동", "abc");
    }

    private static MessageSource createMessageSource() {
        ResourceBundleMessageSource messageSource = new ResourceBundleMessageSource();
        messageSource.setBasename("week11/messages");
        messageSource.setDefaultEncoding("UTF-8");
        return messageSource;
    }

    private static void run(MessageSource messageSource, String step, String title,
                            String name, String age) {
        log.info("");
        log.info("[{}] {} : name=\"{}\", age=\"{}\"", step, title, name, age);

        SignupForm form = new SignupForm();
        DataBinder binder = new DataBinder(form, "signupForm");
        binder.addValidators(new SignupFormValidator());

        MutablePropertyValues values = new MutablePropertyValues();
        values.add("name", name);
        values.add("age", age);

        binder.bind(values);
        binder.validate();

        BindingResult result = binder.getBindingResult();

        log.info("    바인딩 결과    : name=\"{}\", age={}", form.getName(), form.getAge());
        log.info("    전체 오류 개수 : {}", result.getErrorCount());

        for (FieldError error : result.getFieldErrors()) {
            log.info("    - 필드명         : {}", error.getField());
            log.info("      오류 코드 목록 : {}", Arrays.toString(error.getCodes()));
            log.info("      최종 메시지    : {}", messageSource.getMessage(error, Locale.KOREA));
        }
    }
}
