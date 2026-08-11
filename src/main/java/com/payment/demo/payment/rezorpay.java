package com.payment.demo.payment;

import org.springframework.stereotype.Component;

@Component

public class rezorpay implements PaymentService {

    @Override

    public String pay(){
        String payment="Rezorpay payment";
        System.out.println("Payment from:"+payment);
        return payment;





    }
}
