package ru.sfedu.anaskuzmi.model;

import java.time.LocalDate;

public class Driver {
    private User user;
    private String licenseNumber;
    private String licenseCategory;
    private LocalDate employmentDate;
    private LocalDate medicalCertificateValidUntil;
    private String phone;
    private UserEnums.ShiftStatus currentShiftStatus;

    public Driver() {}

    public Driver(User user, String licenseNumber, String licenseCategory) {
        this.user = user;
        this.licenseNumber = licenseNumber;
        this.licenseCategory = licenseCategory;
        this.currentShiftStatus = UserEnums.ShiftStatus.NOT_STARTED;
    }

    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }
    
    public String getLicenseNumber() { return licenseNumber; }
    public void setLicenseNumber(String licenseNumber) { this.licenseNumber = licenseNumber; }

    public String getLicenseCategory() { return licenseCategory; }
    public void setLicenseCategory(String licenseCategory) { this.licenseCategory = licenseCategory; }

    public LocalDate getEmploymentDate() { return employmentDate; }
    public void setEmploymentDate(LocalDate employmentDate) { this.employmentDate = employmentDate; }

    public LocalDate getMedicalCertificateValidUntil() { return medicalCertificateValidUntil; }
    public void setMedicalCertificateValidUntil(LocalDate medicalCertificateValidUntil) { this.medicalCertificateValidUntil = medicalCertificateValidUntil; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public UserEnums.ShiftStatus getCurrentShiftStatus() { return currentShiftStatus; }
    public void setCurrentShiftStatus(UserEnums.ShiftStatus currentShiftStatus) { this.currentShiftStatus = currentShiftStatus; }

	@Override
	public String toString() {
		return "Driver [user=" + user + ", licenseNumber=" + licenseNumber + ", licenseCategory=" + licenseCategory
				+ ", employmentDate=" + employmentDate + ", medicalCertificateValidUntil="
				+ medicalCertificateValidUntil + ", phone=" + phone + ", currentShiftStatus=" + currentShiftStatus
				+ ", getUser()=" + getUser() + ", getLicenseNumber()=" + getLicenseNumber() + ", getLicenseCategory()="
				+ getLicenseCategory() + ", getEmploymentDate()=" + getEmploymentDate()
				+ ", getMedicalCertificateValidUntil()=" + getMedicalCertificateValidUntil() + ", getPhone()="
				+ getPhone() + ", getCurrentShiftStatus()=" + getCurrentShiftStatus() + "]";
	}

}