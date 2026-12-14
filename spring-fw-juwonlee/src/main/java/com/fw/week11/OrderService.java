package com.fw.week11;

import java.util.Arrays;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.MutablePropertyValues;
import org.springframework.core.convert.ConversionService;
import org.springframework.stereotype.Service;
import org.springframework.validation.BindingResult;
import org.springframework.validation.DataBinder;
import org.springframework.validation.FieldError;

@Slf4j
@Service
@RequiredArgsConstructor
public class OrderService {

    private final ConversionService conversionService;

    public void order(String productCode, String deliveryDate) {
        MutablePropertyValues propertyValues = new MutablePropertyValues();
        propertyValues.add("productCode", productCode);
        propertyValues.add("deliveryDate", deliveryDate);

        OrderForm form = new OrderForm();
        DataBinder binder = new DataBinder(form, "orderForm");
        binder.setConversionService(conversionService);
        binder.bind(propertyValues);

        BindingResult result = binder.getBindingResult();
        log.info("===== 주문 입력: productCode=\"{}\", deliveryDate=\"{}\" =====", productCode, deliveryDate);
        if (!result.hasErrors()) {
            log.info("상품 코드: {}", form.getProductCode().getCode());
            log.info("배송일: {}", form.getDeliveryDate());
            log.info("배송일 문자열 변환: {}", conversionService.convert(form.getDeliveryDate(), String.class));
            return;
        }
        for (FieldError error : result.getFieldErrors()) {
            log.info("오류 필드: {}, 오류 코드: {}", error.getField(), Arrays.toString(error.getCodes()));
        }
    }
}
