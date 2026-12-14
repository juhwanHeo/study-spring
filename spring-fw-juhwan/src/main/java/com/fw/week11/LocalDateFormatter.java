package com.fw.week11;

import java.text.ParseException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;
import java.util.Locale;
import org.springframework.format.Formatter;

public class LocalDateFormatter implements Formatter<LocalDate> {

  private static final DateTimeFormatter DATE_FORMAT = DateTimeFormatter.ofPattern("uuuu/MM/dd", Locale.ROOT)
      .withResolverStyle(ResolverStyle.STRICT);

  @Override
  public LocalDate parse(String text, Locale locale) throws ParseException {
    try {
      return LocalDate.parse(text, DATE_FORMAT);
    } catch (DateTimeParseException exception) {
      ParseException parseException = new ParseException(exception.getMessage(), exception.getErrorIndex());
      parseException.initCause(exception);
      throw parseException;
    }
  }

  @Override
  public String print(LocalDate date, Locale locale) {
    return DATE_FORMAT.format(date);
  }
}
