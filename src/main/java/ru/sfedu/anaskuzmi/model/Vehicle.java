package ru.sfedu.anaskuzmi.model;
import java.util.UUID;
public class Vehicle{
	private UUID id;
    private String plateNumber;
    private String model;
    private String manufacturer;
    private TripEnums.VehicleCondition condition;
    
    public Vehicle(String plateNumber, String model, TripEnums.VehicleCondition condition) {
        this.id = UUID.randomUUID();
        this.plateNumber = plateNumber;
        this.model = model;
        this.condition = condition;
    }

	public String getModel() {
		return model;
	}

	public void setModel(String model) {
		this.model = model;
	}

	public TripEnums.VehicleCondition getCondition() {
		return condition;
	}

	public void setCondition(TripEnums.VehicleCondition condition) {
		this.condition = condition;
	}

	@Override
	public String toString() {
		return "Vehicle [model=" + model + ", condition=" + condition + "]";
	}
    
}
