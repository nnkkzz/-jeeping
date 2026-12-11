package ru.sfedu.anaskuzmi.model;

import java.math.BigDecimal;
import java.util.UUID;

public class Payment {
    private UUID id;
    private BookingEnums.PaymentType paymentType;
    private BigDecimal amount;

    public Payment() {}

    public Payment(BookingEnums.PaymentType paymentType, BigDecimal amount) {
        this.id = UUID.randomUUID();
        this.paymentType = paymentType;
        this.amount = amount;
    }

    public UUID getId() { return id; }
    public BookingEnums.PaymentType getPaymentType() { return paymentType; }
    public void setPaymentType(BookingEnums.PaymentType paymentType) { this.paymentType = paymentType; }
    public BigDecimal getAmount() { return amount; }
    public void setAmount(BigDecimal amount) { this.amount = amount; }

    @Override
    public String toString() {
        return "Payment{amount=" + amount + ", type=" + paymentType + '}';
    }
}