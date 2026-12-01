package com.fw.week11;

import java.time.LocalDate;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class OrderForm {
    private ProductCode productCode;
    private LocalDate deliveryDate;
}
