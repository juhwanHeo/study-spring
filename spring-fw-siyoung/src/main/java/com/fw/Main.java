package com.fw;

import com.fw.week11.OrderForm;
import com.fw.week11.OrderFormBinding;
import java.util.Scanner;
import org.springframework.validation.BindingResult;

public class Main {
  public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);
    System.out.print("상품 코드를 입력하세요: ");
    String productCode = scanner.nextLine();
    System.out.print("배송일을 입력하세요 (yyyy/MM/dd): ");
    String deliveryDate = scanner.nextLine();

    OrderFormBinding orderFormBinding = new OrderFormBinding();
    BindingResult bindingResult = orderFormBinding.bind(productCode, deliveryDate);
    if (bindingResult.hasErrors()) {
      System.out.println("주문 정보를 확인해주세요.");
      if (bindingResult.hasFieldErrors("productCode")) {
        System.out.println("상품 코드는 공백일 수 없습니다.");
      }
      if (bindingResult.hasFieldErrors("deliveryDate")) {
        System.out.println("배송일은 yyyy/MM/dd 형식의 실제 날짜를 입력해주세요.");
      }
    } else {
      OrderForm orderForm = (OrderForm) bindingResult.getTarget();
      System.out.println("상품 코드: " + orderForm.getProductCode().getCode());
      System.out.println("배송일: " + orderFormBinding.formatDeliveryDate(orderForm.getDeliveryDate()));
    }
  }
}