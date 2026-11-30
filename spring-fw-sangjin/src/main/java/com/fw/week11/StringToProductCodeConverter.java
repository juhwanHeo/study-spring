package com.fw.week11;

import org.springframework.core.convert.converter.Converter;

import java.util.Locale;

public class StringToProductCodeConverter implements Converter<String, ProductCode> {

    @Override
    public ProductCode convert(String source) {
        String code = source.strip();
        if (code.isEmpty()) {
            throw new IllegalArgumentException("상품 코드는 빈 문자열일 수 없습니다.");
        }
        return new ProductCode(code.toUpperCase(Locale.ROOT));
    }
}
