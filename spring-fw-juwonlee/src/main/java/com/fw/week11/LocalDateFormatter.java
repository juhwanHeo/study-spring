package com.fw.week11;

import java.text.ParseException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;
import java.util.Locale;

import org.springframework.format.Formatter;

public class LocalDateFormatter implements Formatter<LocalDate> {

    // STRICT 모드는 2026/02/30 같은 존재하지 않는 날짜를 거부한다. (STRICT에서는 연도 패턴으로 uuuu를 사용)
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("uuuu/MM/dd")
            .withResolverStyle(ResolverStyle.STRICT);

    @Override
    public LocalDate parse(String text, Locale locale) throws ParseException {
        try {
            return LocalDate.parse(text, FORMATTER.withLocale(locale));
        } catch (DateTimeParseException exception) {
            ParseException parseException = new ParseException(exception.getMessage(), exception.getErrorIndex());
            parseException.initCause(exception);
            throw parseException;
        }
    }

    @Override
    public String print(LocalDate object, Locale locale) {
        return FORMATTER.withLocale(locale).format(object);
    }
}
