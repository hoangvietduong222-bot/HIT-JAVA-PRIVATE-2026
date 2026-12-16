package controller;

import service.PaymentService;
import service.impl.BankPaymentService;
import service.impl.MoMoPaymentService;

public class PaymentController {
    public String pay(String orderId, int method) {
        if (orderId == null || orderId.trim().isEmpty()) {
            return "ID đơn hàng không được để trống.";
        }
        PaymentService paymentService;
        if (method == 1) {
            paymentService = new MoMoPaymentService();
        } else if (method == 2) {
            paymentService = new BankPaymentService();
        } else {
            return "Lựa chọn không hợp lệ!";
        }
        return paymentService.pay(orderId.trim());
    }
}
