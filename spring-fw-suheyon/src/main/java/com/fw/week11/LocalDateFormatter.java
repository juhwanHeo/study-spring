package com.fw.week11;

import java.text.ParseException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;
import java.util.Locale;
import org.springframework.format.Formatter;

public class LocalDateFormatter implements Formatter<LocalDate> {

  // "2026/02/30"처럼 존재하지 않는 날짜는 변환에 실패하도록 구현
  private static final DateTimeFormatter FORMATTER =
      DateTimeFormatter.ofPattern("uuuu/MM/dd").withResolverStyle(ResolverStyle.STRICT);

  @Override
  public LocalDate parse(String text, Locale locale) throws ParseException {
    try {
      return LocalDate.parse(text, FORMATTER);
    } catch (DateTimeParseException e) {
      throw new ParseException("날짜 형식이 올바르지 않습니다: " + text, e.getErrorIndex());
    }
  }

  @Override
  public String print(LocalDate date, Locale locale) {
    return date.format(FORMATTER);
  }
}
