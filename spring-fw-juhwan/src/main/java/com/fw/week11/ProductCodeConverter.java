package com.fw.week11;

import java.util.Locale;
import org.springframework.core.convert.converter.Converter;

public class ProductCodeConverter implements Converter<String, ProductCode> {

  @Override
  public ProductCode convert(String source) {
    String code = source.strip();
    if (code.isEmpty()) {
      throw new IllegalArgumentException("Product code must not be blank");
    }
    return new ProductCode(code.toUpperCase(Locale.ROOT));
  }
}
