package ru.sfedu.anaskuzmi.model;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class Booking {
    private UUID id;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private BookingEnums.BookingStatus status;
    private Payment payment;
    private List<RouteLocation> route;
    private User client;

    public Booking() {
        this.route = new ArrayList<>();
        this.status = BookingEnums.BookingStatus.NEW;
    }
    public Booking(LocalDateTime startTime, LocalDateTime endTime, User client) {
        this.id = UUID.randomUUID();
        this.startTime = startTime;
        this.endTime = endTime;
        this.client = client;
        this.route = new ArrayList<>();
        this.status = BookingEnums.BookingStatus.NEW;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public LocalDateTime getStartTime() {
        return startTime;
    }

    public void setStartTime(LocalDateTime startTime) {
        this.startTime = startTime;
    }

    public LocalDateTime getEndTime() {
        return endTime;
    }

    public void setEndTime(LocalDateTime endTime) {
        this.endTime = endTime;
    }

    public BookingEnums.BookingStatus getStatus() {
        return status;
    }

    public void setStatus(BookingEnums.BookingStatus status) {
        this.status = status;
    }

    public Payment getPayment() {
        return payment;
    }

    public void setPayment(Payment payment) {
        this.payment = payment;
    }

    public List<RouteLocation> getRoute() {
        return route;
    }

    public void setRoute(List<RouteLocation> route) {
        this.route = route;
    }

    public User getClient() {
        return client;
    }

    public void setClient(User client) {
        this.client = client;
    }

    public void addRouteLocation(RouteLocation location) {
        this.route.add(location);
    }
	@Override
	public String toString() {
		return "Booking [id=" + id + ", startTime=" + startTime + ", endTime=" + endTime + ", status=" + status
				+ ", payment=" + payment + ", route=" + route + ", client=" + client + ", getId()=" + getId()
				+ ", getStartTime()=" + getStartTime() + ", getEndTime()=" + getEndTime() + ", getStatus()="
				+ getStatus() + ", getPayment()=" + getPayment() + ", getRoute()=" + getRoute() + ", getClient()="
				+ getClient() + "]";
	}

    
}