package ru.sfedu.anaskuzmi.model;

import java.util.UUID;

public class User {
    private UUID id;
    private String login;
    private String passwordHash;
    private String email;
    private String phone;
    private UserEnums.AccountStatus accountStatus;
    private UserEnums.UserRole role;

    public User() {}

    public User(String login, String passwordHash, String email, UserEnums.UserRole role) {
        this.id = UUID.randomUUID();
        this.login = login;
        this.passwordHash = passwordHash;
        this.email = email;
        this.role = role;
        this.accountStatus = UserEnums.AccountStatus.UNCONFIRMED;
    }

    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }

    public String getLogin() { return login; }
    public void setLogin(String login) { this.login = login; }

    public String getPasswordHash() { return passwordHash; }
    public void setPasswordHash(String passwordHash) { this.passwordHash = passwordHash; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public UserEnums.AccountStatus getAccountStatus() { return accountStatus; }
    public void setAccountStatus(UserEnums.AccountStatus accountStatus) { this.accountStatus = accountStatus; }

    public UserEnums.UserRole getRole() { return role; }
    public void setRole(UserEnums.UserRole role) { this.role = role; }

	@Override
	public String toString() {
		return "User [id=" + id + ", login=" + login + ", passwordHash=" + passwordHash + ", email=" + email
				+ ", phone=" + phone + ", accountStatus=" + accountStatus + ", role=" + role + ", getId()=" + getId()
				+ ", getLogin()=" + getLogin() + ", getPasswordHash()=" + getPasswordHash() + ", getEmail()="
				+ getEmail() + ", getPhone()=" + getPhone() + ", getAccountStatus()=" + getAccountStatus()
				+ ", getRole()=" + getRole() + "]";
	}

    
}
