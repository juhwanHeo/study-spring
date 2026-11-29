package com.fw.week11;

import java.time.LocalDate;
import lombok.Data;

@Data
public class OrderForm {

  private ProductCode productCode;
  private LocalDate deliveryDate;
}
