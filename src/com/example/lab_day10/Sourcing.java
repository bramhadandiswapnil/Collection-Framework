package com.example.lab_day10;

public class Sourcing {

	int sourceId;
	String sourceName;
	double basicSalary;
	double HPAPer;
	double DAPer;
	int enrollmentTarget;
	int enrollmentReached;
	double perkperEnrollment;
	
	public Sourcing(int sourceId, String sourceName, double basicSalary, double hPAPer, double dAPer,
			int enrollmentTarget, int enrollmentReached, double perkperEnrollment) {
		super();
		this.sourceId = sourceId;
		this.sourceName = sourceName;
		this.basicSalary = basicSalary;
		HPAPer = hPAPer;
		DAPer = dAPer;
		this.enrollmentTarget = enrollmentTarget;
		this.enrollmentReached = enrollmentReached;
		this.perkperEnrollment = perkperEnrollment;
	}



	public double calculateGrossSalary() {
		return this.basicSalary+this.HPAPer+this.DAPer+(((this.enrollmentReached/this.enrollmentTarget)*100)*this.perkperEnrollment);
	}
	
}
