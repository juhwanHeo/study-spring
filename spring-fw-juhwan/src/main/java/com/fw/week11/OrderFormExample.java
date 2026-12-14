package com.fw.week11;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.MutablePropertyValues;
import org.springframework.format.support.FormattingConversionService;
import org.springframework.validation.BindingResult;
import org.springframework.validation.DataBinder;
import org.springframework.validation.FieldError;

@Slf4j
public class OrderFormExample {

  public static void run() {
    FormattingConversionService conversionService = new FormattingConversionService();
    conversionService.addConverter(new ProductCodeConverter());
    conversionService.addFormatter(new LocalDateFormatter());

    runExample("Valid order input", " book-001 ", "2026/10/25", conversionService);
    runExample("Invalid product code", " ", "2026/10/25", conversionService);
    runExample("Invalid delivery date", "book-001", "2026/02/30", conversionService);
  }

  private static void runExample(String title, String productCode, String deliveryDate,
      FormattingConversionService conversionService) {
    OrderForm form = new OrderForm();
    DataBinder binder = new DataBinder(form, "orderForm");
    binder.setConversionService(conversionService);

    MutablePropertyValues values = new MutablePropertyValues();
    values.add("productCode", productCode);
    values.add("deliveryDate", deliveryDate);
    binder.bind(values);

    log.info("{}", title);
    BindingResult result = binder.getBindingResult();
    if (result.hasErrors()) {
      for (FieldError error : result.getFieldErrors()) {
        log.info("Field={}, error code={}", error.getField(), error.getCode());
      }
      return;
    }

    log.info("Binding result: productCode={}, deliveryDate={}", form.getProductCode().value(), form.getDeliveryDate());
    log.info("Formatted delivery date={}", conversionService.convert(form.getDeliveryDate(), String.class));
  }
}
