package ru.sfedu.anaskuzmi.model;

public class ClientProfile {
    private User user;
    private String fullName;
    private String passportData;

    public ClientProfile() {}

    public ClientProfile(User user, String fullName, String passportData) {
        this.user = user;
        this.fullName = fullName;
        this.passportData = passportData;
    }

    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }
    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }
    public String getPassportData() { return passportData; }
    public void setPassportData(String passportData) { this.passportData = passportData; }

	@Override
	public String toString() {
		return "ClientProfile [user=" + user + ", fullName=" + fullName + ", passportData=" + passportData
				+ ", getUser()=" + getUser() + ", getFullName()=" + getFullName() + ", getPassportData()="
				+ getPassportData() + "]";
	}

   
}
