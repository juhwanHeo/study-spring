package com.fw.week12;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@Service
public class PaymentService {

    private static final Logger log =
            LoggerFactory.getLogger(PaymentService.class);

    private int balance = 50_000;

    // 주문 ID → 결제 ID
    private final Map<String, String> paymentResults = new HashMap<>();

    public synchronized String pay(String orderId) {
        // TODO 1: 이미 결제한 주문이면 기존 결제 ID를 반환해주세요.

        if (balance < 10_000) {
            throw new IllegalStateException("잔액이 부족합니다.");
        }

        balance -= 10_000;
        String paymentId = UUID.randomUUID().toString();

        // TODO 2: 주문 ID와 결제 ID를 paymentResults에 저장해주세요.

        log.info("실제 결제 실행: {}", orderId);
        return paymentId;
    }

    public synchronized int getBalance() {
        return balance;
    }
}
