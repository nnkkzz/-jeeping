package ru.sfedu.anaskuzmi.model;

import java.time.LocalDateTime;
import java.util.UUID;

public class Trip {
    private UUID id;
    private LocalDateTime startDate;
    private LocalDateTime endDate;
    private TripEnums.TripStatus status;
    private Vehicle vehicle;
    private Crew crew;
    private Booking booking;
    private TourLocation tourLocation;

   public Trip() {}
   
   public Trip(LocalDateTime startDate, LocalDateTime endDate, TripEnums.TripStatus status) {
        this.id = UUID.randomUUID();
        this.startDate = startDate;
        this.endDate = endDate;
        this.status = status;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public LocalDateTime getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDateTime startDate) {
        this.startDate = startDate;
    }

    public LocalDateTime getEndDate() {
        return endDate;
    }

    public void setEndDate(LocalDateTime endDate) {
        this.endDate = endDate;
    }

    public TripEnums.TripStatus getStatus() {
        return status;
    }

    public void setStatus(TripEnums.TripStatus status) {
        this.status = status;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public void setVehicle(Vehicle vehicle) {
        this.vehicle = vehicle;
    }

    public Crew getCrew() {
        return crew;
    }

    public void setCrew(Crew crew) {
        this.crew = crew;
    }

    public Booking getBooking() {
        return booking;
    }

    public void setBooking(Booking booking) {
        this.booking = booking;
    }

    public TourLocation getRouteLocation() {
        return tourLocation;
    }

    public void setRouteLocation(TourLocation routeLocation) {
        this.tourLocation = routeLocation;
    }

	@Override
	public String toString() {
		return "Trip [id=" + id + ", startDate=" + startDate + ", endDate=" + endDate + ", status=" + status
				+ ", vehicle=" + vehicle + ", getId()=" + getId() + ", getStartDate()=" + getStartDate()
				+ ", getEndDate()=" + getEndDate() + ", getStatus()=" + getStatus() + ", getVehicle()=" + getVehicle()
				+ "]";
	}

 
}
