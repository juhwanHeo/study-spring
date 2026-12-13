package com.fw.week11;

import java.time.LocalDate;
import org.springframework.beans.MutablePropertyValues;
import org.springframework.format.support.FormattingConversionService;
import org.springframework.validation.BindingResult;
import org.springframework.validation.DataBinder;

public class OrderFormBinding {

  private final FormattingConversionService conversionService = createConversionService();

  public BindingResult bind(String productCode, String deliveryDate) {
    OrderForm orderForm = new OrderForm();
    DataBinder dataBinder = new DataBinder(orderForm, "orderForm");
    dataBinder.setConversionService(conversionService);

    MutablePropertyValues propertyValues = new MutablePropertyValues();
    propertyValues.add("productCode", productCode);
    propertyValues.add("deliveryDate", deliveryDate);
    dataBinder.bind(propertyValues);

    return dataBinder.getBindingResult();
  }

  public String formatDeliveryDate(LocalDate deliveryDate) {
    return conversionService.convert(deliveryDate, String.class);
  }

  private FormattingConversionService createConversionService() {
    FormattingConversionService conversionService = new FormattingConversionService();
    conversionService.addConverter(new ProductCodeConverter());
    conversionService.addFormatter(new LocalDateFormatter());
    return conversionService;
  }
}
