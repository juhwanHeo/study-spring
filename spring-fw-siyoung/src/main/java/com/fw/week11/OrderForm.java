package com.fw.week11;

import java.time.LocalDate;

public class OrderForm {

  private ProductCode productCode;
  private LocalDate deliveryDate;

  public ProductCode getProductCode() {
    return productCode;
  }

  public void setProductCode(ProductCode productCode) {
    this.productCode = productCode;
  }

  public LocalDate getDeliveryDate() {
    return deliveryDate;
  }

  public void setDeliveryDate(LocalDate deliveryDate) {
    this.deliveryDate = deliveryDate;
  }
}
