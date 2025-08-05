package com.example.has_a_relation;

public class Engine {
	private String model;
	private int engineCapacity;
	
	public Engine(String model, int engineCapacity) {
		super();
		this.model = model;
		this.engineCapacity = engineCapacity;
		if(this.engineCapacity < 0) {
			System.err.println("Error Invalid Input");
			System.exit(0);
		}
	}

	public String getModel() {
		return model;
	}

	public void setModel(String model) {
		this.model = model;
	}

	public int getEngineCapacity() {
		return engineCapacity;
	}

	public void setEngineCapacity(int engineCapacity) {
		this.engineCapacity = engineCapacity;
	}

	@Override
	public String toString() {
		return "Engine model: " + model + ", Engine Capacity: " + engineCapacity+"cc";
	} 
	 
	
	
}
