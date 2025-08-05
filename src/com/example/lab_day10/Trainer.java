package com.example.lab_day10;

public class Trainer {

	int TrainerId;
	String TrainerName;
	double basicSalary;
	double HPAPer;
	double DAPer;
	int batchCount;
	double perkPerBatch;
	
	public Trainer(int trainerId, String trainerName, double basicSalary, double hPAPer, double dAPer, int batchCount,
			double perkPerBatch) {
		super();
		TrainerId = trainerId;
		TrainerName = trainerName;
		this.basicSalary = basicSalary;
		HPAPer = hPAPer;
		DAPer = dAPer;
		this.batchCount = batchCount;
		this.perkPerBatch = perkPerBatch;
	}
	
	public double calculateGrossSalary() {
		return this.basicSalary+this.HPAPer+this.DAPer+(this.batchCount + this.perkPerBatch);
	}
	
	
}
