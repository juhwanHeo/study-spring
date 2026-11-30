package com.fw.week11;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.MutablePropertyValues;
import org.springframework.core.convert.ConversionService;
import org.springframework.format.support.FormattingConversionService;
import org.springframework.validation.BindingResult;
import org.springframework.validation.DataBinder;
import org.springframework.validation.FieldError;

import java.util.Arrays;

@Slf4j
public class Week11OrderMain {

    public static void main(String[] args) {
        ConversionService conversionService = createConversionService();

        run(conversionService, "STEP 1", "정상 입력", " book-001 ", "2026/10/25");
        run(conversionService, "STEP 2", "상품 코드 오류", " ", "2026/10/25");
        run(conversionService, "STEP 3", "날짜 오류", "book-001", "2026/02/30");
    }

    private static ConversionService createConversionService() {
        FormattingConversionService conversionService = new FormattingConversionService();
        conversionService.addConverter(new StringToProductCodeConverter());
        conversionService.addFormatter(new LocalDateFormatter());
        return conversionService;
    }

    private static void run(ConversionService conversionService, String step, String title,
                            String productCode, String deliveryDate) {
        log.info("");
        log.info("[{}] {} : productCode=\"{}\", deliveryDate=\"{}\"",
                step, title, productCode, deliveryDate);

        OrderForm form = new OrderForm();
        DataBinder binder = new DataBinder(form, "orderForm");
        binder.setConversionService(conversionService);

        MutablePropertyValues values = new MutablePropertyValues();
        values.add("productCode", productCode);
        values.add("deliveryDate", deliveryDate);

        binder.bind(values);

        BindingResult result = binder.getBindingResult();

        if (result.hasErrors()) {
            for (FieldError error : result.getFieldErrors()) {
                log.info("    - 필드명         : {}", error.getField());
                log.info("      오류 코드      : {}", error.getCode());
                log.info("      오류 코드 목록 : {}", Arrays.toString(error.getCodes()));
            }
            return;
        }

        log.info("    상품 코드             : {}", form.getProductCode().value());
        log.info("    배송일 (LocalDate)    : {}", form.getDeliveryDate());
        log.info("    배송일 (문자열 재변환): {}",
                conversionService.convert(form.getDeliveryDate(), String.class));
    }
}
