package com.fw.week11;

public class ProductCode {

  private final String code;

  public ProductCode(String code) {
    this.code = code;
  }

  public String getCode() {
    return code;
  }

  @Override
  public String toString() {
    return code;
  }
}
