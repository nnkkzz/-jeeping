package ru.sfedu.anaskuzmi.model;

public class TripEnums {

    public enum TripStatus {
        PLANNED, 
        ON_THE_WAY, 
        ARRIVED, 
        FINISHED, 
        CANCELLED
    }

    public enum VehicleCondition {
        OPERATIONAL, 
        IN_SERVICE, 
        UNDER_MAINTENANCE, 
        BROKEN
    }

    public enum RouteDifficulty {
        EASY, 
        MEDIUM, 
        HARD, 
        EXTREME
    }

    public enum EquipmentType {
        HELMET, 
        LIFE_JACKET, 
        GLOVES, 
        BOOTS, 
        RAINCOAT, 
        FIRST_AID_KIT, 
        COMMUNICATION_RADIO, 
        NONE
    }
}
