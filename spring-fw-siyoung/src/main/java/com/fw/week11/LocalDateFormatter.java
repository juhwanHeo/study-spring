package com.fw.week11;

import java.text.ParseException;
import java.time.LocalDate;
import java.time.chrono.IsoEra;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeFormatterBuilder;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;
import java.time.temporal.ChronoField;
import java.util.Locale;
import org.springframework.format.Formatter;

public class LocalDateFormatter implements Formatter<LocalDate> {

  private static final DateTimeFormatter DATE_FORMATTER =
      new DateTimeFormatterBuilder()
          .appendPattern("yyyy/MM/dd")
          .parseDefaulting(ChronoField.ERA, IsoEra.CE.getValue())
          .toFormatter(Locale.ROOT)
          .withResolverStyle(ResolverStyle.STRICT);

  @Override
  public LocalDate parse(String text, Locale locale) throws ParseException {
    try {
      return LocalDate.parse(text, DATE_FORMATTER);
    } catch (DateTimeParseException e) {
      ParseException parseException =
          new ParseException("배송일 형식이 올바르지 않습니다.", Math.max(e.getErrorIndex(), 0));
      parseException.initCause(e);
      throw parseException;
    }
  }

  @Override
  public String print(LocalDate object, Locale locale) {
    return DATE_FORMATTER.format(object);
  }
}
