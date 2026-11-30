package com.fw.week11;

import org.springframework.core.convert.converter.Converter;

public class ProductCodeConverter implements Converter<String, ProductCode> {

  @Override
  public ProductCode convert(String source) {
    // 입력값의 앞뒤 공백을 제거
    String code = source.trim();
    // 빈 문자열이면 IllegalArgumentException을 발생
    if (code.isEmpty()) {
      throw new IllegalArgumentException("상품 코드가 비어 있습니다.");
    }
    // 대문자로 변환
    return new ProductCode(code.toUpperCase());
  }
}
