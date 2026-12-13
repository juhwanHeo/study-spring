package com.fw.week12;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class PaymentExample {

    private static final Logger log =
            LoggerFactory.getLogger(PaymentExample.class);

    public static void run() {
        PaymentService service = new PaymentService();

        // 1. 최초 결제
        String first = service.pay("ORDER-001");

        // 2. 응답을 받지 못했다고 가정하고 같은 주문 재요청
        String retry = service.pay("ORDER-001");

        log.info("최초 결제 ID: {}", first);
        log.info("재요청 결제 ID: {}", retry);
        log.info("동일 결제 ID: {}", first.equals(retry));
        log.info("동일 주문 재요청 후 잔액: {}", service.getBalance());

        // 3. 새로운 주문 결제
        String second = service.pay("ORDER-002");

        log.info("새 주문 결제 ID: {}", second);
        log.info("새 주문 결제 후 잔액: {}", service.getBalance());
    }
}
