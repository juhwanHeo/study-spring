package com.fw;

import com.fw.week11.AppConfig;
import com.fw.week11.OrderForm;
import com.fw.week11.SignupForm;
import com.fw.week11.SignupFormValidator;
import java.util.Arrays;
import java.util.Locale;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.MutablePropertyValues;
import org.springframework.context.MessageSource;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.core.convert.ConversionService;
import org.springframework.validation.BindingResult;
import org.springframework.validation.DataBinder;
import org.springframework.validation.FieldError;

@Slf4j
public class Main {

  public static void main(String[] args) {

    AnnotationConfigApplicationContext ctx = new AnnotationConfigApplicationContext(AppConfig.class);
    MessageSource messageSource = ctx.getBean(MessageSource.class);
    ConversionService conversionService = ctx.getBean(ConversionService.class);

    // [과제 1] 입력값
    log.info("[Task 1] Signup Validation");
    signup("정상 입력", "홍길동", "20", messageSource);
    signup("검증 실패", " ", "13", messageSource);
    signup("타입 변환 실패", "홍길동", "abc", messageSource);

    // [과제 2] 입력값
    log.info("[Task 2] Order Conversion");
    order("정상 입력", " book-001 ", "2026/10/25", conversionService);
    order("상품 코드 오류", " ", "2026/10/25", conversionService);
    order("날짜 오류", "book-001", "2026/02/30", conversionService);

    ctx.close();
  }

  private static void order(String title, String productCode, String deliveryDate, ConversionService conversionService) {
    log.info("[{}] Input ProductCode: {}, DeliveryDate: {}", title, productCode, deliveryDate);

    MutablePropertyValues values = new MutablePropertyValues();
    values.add("productCode", productCode);
    values.add("deliveryDate", deliveryDate);

    OrderForm form = new OrderForm();
    DataBinder binder = new DataBinder(form, "orderForm");
    binder.setConversionService(conversionService);

    binder.bind(values);

    BindingResult result = binder.getBindingResult();

    // 정상 입력은 바인딩된 상품 코드와 배송일을 출력
    if (!result.hasErrors()) {
      log.info("[Binding] ProductCode: {}, DeliveryDate: {}", form.getProductCode().getCode(), form.getDeliveryDate());
      // ConversionService를 사용하여 배송일을 다시 문자열로 변환한 결과도 출력
      log.info("[Print] DeliveryDate: {}", conversionService.convert(form.getDeliveryDate(), String.class));
      return;
    }

    // 잘못된 입력은 오류가 발생한 필드명과 오류 코드를 출력
    for (FieldError error : result.getFieldErrors()) {
      log.info("[FieldError] Field: {}, Code: {}", error.getField(), error.getCode());
    }
  }

  private static void signup(String title, String name, String age, MessageSource messageSource) {
    log.info("[{}] Input Name: {}, Age: {}", title, name, age);

    MutablePropertyValues values = new MutablePropertyValues();
    values.add("name", name);
    values.add("age", age);

    SignupForm form = new SignupForm();
    DataBinder binder = new DataBinder(form, "signupForm");
    binder.setValidator(new SignupFormValidator());

    binder.bind(values);
    binder.validate();

    BindingResult result = binder.getBindingResult();

    // 바인딩된 객체의 이름과 나이
    log.info("[Binding] Name: {}, Age: {}", form.getName(), form.getAge());
    // 전체 오류 개수
    log.info("[Errors] Count: {}", result.getErrorCount());

    for (FieldError error : result.getFieldErrors()) {
      // 각 필드 오류의 필드명, 오류 코드 목록, 최종 메시지
      log.info("[FieldError] Field: {}, Codes: {}, Message: {}",
          error.getField(), Arrays.toString(error.getCodes()),
          messageSource.getMessage(error, Locale.getDefault()));
    }
  }
}
