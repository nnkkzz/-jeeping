package ru.sfedu.anaskuzmi.model;

public class Administrator {
    private User user;
    private String fullName;

    public Administrator() {
    }

    public Administrator(User user, String fullName, String email) {
        this.user = user;
        this.fullName = fullName;
    }

    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }

    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }

	@Override
	public String toString() {
		return "Administrator [user=" + user + ", fullName=" + fullName + ", getUser()=" + getUser()
				+ ", getFullName()=" + getFullName() + "]";
	}
   
}
