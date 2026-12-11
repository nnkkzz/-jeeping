package ru.sfedu.anaskuzmi.model;

import java.util.UUID;

public class RouteLocation {
    private UUID id;
    private String name;
    private String description;
    private Double longitude;
    private Double latitude;
    private Integer requiredAge;
    private TripEnums.RouteDifficulty difficulty;
    private Integer maxParticipants;
    private Integer durationMinutes;
    private Boolean hasPhotoSpots;
    private TripEnums.EquipmentType requiredEquipment;
    public RouteLocation() {
    }

    public RouteLocation(String name, String description, TripEnums.RouteDifficulty difficulty) {
        this.id = UUID.randomUUID();
        this.name = name;
        this.description = description;
        this.difficulty = difficulty;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Double getLongitude() {
        return longitude;
    }

    public void setLongitude(Double longitude) {
        this.longitude = longitude;
    }

    public Double getLatitude() {
        return latitude;
    }

    public void setLatitude(Double latitude) {
        this.latitude = latitude;
    }

    public Integer getRequiredAge() {
        return requiredAge;
    }

    public void setRequiredAge(Integer requiredAge) {
        this.requiredAge = requiredAge;
    }

    public TripEnums.RouteDifficulty getDifficulty() {
        return difficulty;
    }

    public void setDifficulty(TripEnums.RouteDifficulty difficulty) {
        this.difficulty = difficulty;
    }

    public Integer getMaxParticipants() {
        return maxParticipants;
    }

    public void setMaxParticipants(Integer maxParticipants) {
        this.maxParticipants = maxParticipants;
    }

    public Integer getDurationMinutes() {
        return durationMinutes;
    }

    public void setDurationMinutes(Integer durationMinutes) {
        this.durationMinutes = durationMinutes;
    }

    public Boolean getHasPhotoSpots() {
        return hasPhotoSpots;
    }

    public void setHasPhotoSpots(Boolean hasPhotoSpots) {
        this.hasPhotoSpots = hasPhotoSpots;
    }

    public TripEnums.EquipmentType getRequiredEquipment() {
        return requiredEquipment;
    }

    public void setRequiredEquipment(TripEnums.EquipmentType requiredEquipment) {
        this.requiredEquipment = requiredEquipment;
    }

	@Override
	public String toString() {
		return "RouteLocation [id=" + id + ", name=" + name + ", description=" + description + ", longitude="
				+ longitude + ", latitude=" + latitude + ", requiredAge=" + requiredAge + ", difficulty=" + difficulty
				+ ", maxParticipants=" + maxParticipants + ", durationMinutes=" + durationMinutes + ", hasPhotoSpots="
				+ hasPhotoSpots + ", requiredEquipment=" + requiredEquipment + ", getId()=" + getId() + ", getName()="
				+ getName() + ", getDescription()=" + getDescription() + ", getLongitude()=" + getLongitude()
				+ ", getLatitude()=" + getLatitude() + ", getRequiredAge()=" + getRequiredAge() + ", getDifficulty()="
				+ getDifficulty() + ", getMaxParticipants()=" + getMaxParticipants() + ", getDurationMinutes()="
				+ getDurationMinutes() + ", getHasPhotoSpots()=" + getHasPhotoSpots() + ", getRequiredEquipment()="
				+ getRequiredEquipment() + "]";
	}

    
    }