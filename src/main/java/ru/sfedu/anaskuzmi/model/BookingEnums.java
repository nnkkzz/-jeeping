package ru.sfedu.anaskuzmi.model;

public class BookingEnums {

    public enum BookingStatus {
        NEW, 
        PENDING_PAYMENT, 
        PAID, 
        CONFIRMED_BY_CLIENT, 
        CANCELLED_BY_CLIENT, 
        CANCELLED_BY_COMPANY, 
        COMPLETED
    }

    public enum PaymentType {
        FULL, 
        PREPAYMENT
    }
}