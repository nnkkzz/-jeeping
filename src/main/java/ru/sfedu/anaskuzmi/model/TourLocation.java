package ru.sfedu.anaskuzmi.model;
import java.util.List;

public class TourLocation {
	private java.util.UUID id;
	private String name;
	private String description;
	private String coordinates;
	private Double averageRating;
	private Integer reviewCount;
	private Double durationHours;
	private Double distanceKm;
	private TripEnums.RouteDifficulty routeDifficulty;
	private Integer maxParticipants; 
	private Boolean hasWaterBody;
	private Boolean hasPhotoSpots;
	private List<String> requiredEquipment;
}
