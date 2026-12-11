package ru.sfedu.anaskuzmi.model;

public class UserEnums {

    public enum UserRole {
        CLIENT, 
        DRIVER, 
        ADMINISTRATOR
    }

    public enum AccountStatus {
        BLOCKED, 
        UNCONFIRMED
    }

    public enum ShiftStatus {
        NOT_STARTED, 
        ACTIVE, 
        COMPLETED
    }
}