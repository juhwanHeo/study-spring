package com.fw.week11;

import java.nio.charset.StandardCharsets;
import java.time.LocalDate;

import org.springframework.context.MessageSource;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.support.ResourceBundleMessageSource;
import org.springframework.core.convert.ConversionService;
import org.springframework.format.support.DefaultFormattingConversionService;

@Configuration
@ComponentScan(basePackages = "com.fw.week11")
public class AppConfig {

    @Bean
    public MessageSource messageSource() {
        ResourceBundleMessageSource messageSource = new ResourceBundleMessageSource();
        messageSource.setBasename("week11/messages");
        messageSource.setDefaultEncoding(StandardCharsets.UTF_8.name());
        return messageSource;
    }

    @Bean
    public ConversionService conversionService() {
        // 기본 Converter만 등록하고, 스프링 기본 Formatter는 등록하지 않는다.
        DefaultFormattingConversionService conversionService = new DefaultFormattingConversionService(false);
        conversionService.addConverter(new StringToProductCodeConverter());
        conversionService.addFormatterForFieldType(LocalDate.class, new LocalDateFormatter());
        return conversionService;
    }
}
