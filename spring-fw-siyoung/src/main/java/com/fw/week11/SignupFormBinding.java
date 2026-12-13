package com.fw.week11;

import java.util.List;
import java.util.Locale;
import java.util.stream.Collectors;
import org.springframework.beans.MutablePropertyValues;
import org.springframework.context.MessageSource;
import org.springframework.context.support.ResourceBundleMessageSource;
import org.springframework.validation.BindingResult;
import org.springframework.validation.DataBinder;

public class SignupFormBinding {

  private final MessageSource messageSource = createMessageSource();

  public BindingResult bindAndValidate(String name, String age) {
    SignupForm signupForm = new SignupForm();
    DataBinder dataBinder = new DataBinder(signupForm, "signupForm");
    dataBinder.setValidator(new SignupFormValidator());

    MutablePropertyValues propertyValues = new MutablePropertyValues();
    propertyValues.add("name", name);
    propertyValues.add("age", age);
    dataBinder.bind(propertyValues);
    dataBinder.validate();

    return dataBinder.getBindingResult();
  }

  public List<String> getErrorMessages(BindingResult bindingResult) {
    return bindingResult.getAllErrors().stream()
        .map(error -> messageSource.getMessage(error, Locale.KOREAN))
        .collect(Collectors.toList());
  }

  private MessageSource createMessageSource() {
    ResourceBundleMessageSource messageSource = new ResourceBundleMessageSource();
    messageSource.setBasename("week11.messages");
    messageSource.setDefaultEncoding("UTF-8");
    return messageSource;
  }
}
