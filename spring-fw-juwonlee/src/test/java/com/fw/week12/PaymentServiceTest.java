package com.fw.week12;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

class PaymentServiceTest {

    @Test
    void 같은_주문을_두_번_결제해도_한_번만_차감된다() {
        PaymentService service = new PaymentService();

        String first = service.pay("ORDER-001");
        String retry = service.pay("ORDER-001");

        assertEquals(first, retry);
        assertEquals(40_000, service.getBalance());
    }

    @Test
    void 서로_다른_주문은_각각_결제된다() {
        PaymentService service = new PaymentService();

        String first = service.pay("ORDER-001");
        String second = service.pay("ORDER-002");

        assertNotEquals(first, second);
        assertEquals(30_000, service.getBalance());
    }

    @Test
    void 다른_주문을_결제한_후에도_기존_주문은_중복_결제되지_않는다() {
        PaymentService service = new PaymentService();

        String first = service.pay("ORDER-001");
        service.pay("ORDER-002");
        String retry = service.pay("ORDER-001");

        assertEquals(first, retry);
        assertEquals(30_000, service.getBalance());
    }
}
