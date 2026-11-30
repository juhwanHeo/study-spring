package com.fw.week11;

import org.springframework.format.Formatter;

import java.text.ParseException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;
import java.util.Locale;

public class LocalDateFormatter implements Formatter<LocalDate> {

    private static final DateTimeFormatter FORMATTER = DateTimeFormatter
            .ofPattern("uuuu/MM/dd")
            .withResolverStyle(ResolverStyle.STRICT);

    @Override
    public LocalDate parse(String text, Locale locale) throws ParseException {
        try {
            return LocalDate.parse(text, FORMATTER);
        } catch (DateTimeParseException e) {
            ParseException parseException =
                    new ParseException("유효하지 않은 날짜입니다: " + text, e.getErrorIndex());
            parseException.initCause(e);
            throw parseException;
        }
    }

    @Override
    public String print(LocalDate date, Locale locale) {
        return FORMATTER.format(date);
    }
}
