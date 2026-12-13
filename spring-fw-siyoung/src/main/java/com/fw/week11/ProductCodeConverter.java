package com.fw.week11;

import java.util.Locale;
import org.springframework.core.convert.converter.Converter;

public class ProductCodeConverter implements Converter<String, ProductCode> {

  @Override
  public ProductCode convert(String source) {
    String code = source == null ? "" : source.trim();
    if (code.isEmpty()) {
      throw new IllegalArgumentException("상품 코드는 비어 있을 수 없습니다.");
    }

    return new ProductCode(code.toUpperCase(Locale.ROOT));
  }
}
