package com.fw.week11;

import lombok.Getter;

@Getter
public class ProductCode {
  private final String code;

  public ProductCode(String code) {
    this.code = code;
  }
}
