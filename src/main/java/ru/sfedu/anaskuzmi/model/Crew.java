package ru.sfedu.anaskuzmi.model;

import java.util.UUID;

public class Crew {
    private UUID id;
    private Booking booking; 
    private User member;    
    private String roleInCrew;
    
    public Crew() {}
    public Crew(Booking booking, User member, String roleInCrew) {
        this.id = UUID.randomUUID();
        this.booking = booking;
        this.member = member;
        this.roleInCrew = roleInCrew;
    }
	public UUID getId() {
		return id;
	}
	public void setId(UUID id) {
		this.id = id;
	}
	public Booking getBooking() {
		return booking;
	}
	public void setBooking(Booking booking) {
		this.booking = booking;
	}
	public User getMember() {
		return member;
	}
	public void setMember(User member) {
		this.member = member;
	}
	public String getRoleInCrew() {
		return roleInCrew;
	}
	public void setRoleInCrew(String roleInCrew) {
		this.roleInCrew = roleInCrew;
	}
	@Override
	public String toString() {
		return "Crew [id=" + id + ", booking=" + booking + ", member=" + member + ", roleInCrew=" + roleInCrew
				+ ", getId()=" + getId() + ", getBooking()=" + getBooking() + ", getMember()=" + getMember()
				+ ", getRoleInCrew()=" + getRoleInCrew() + "]";
	}

    
   
}