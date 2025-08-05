package com.examples.elc;

import com.example.lab_day3.Fan;

public class FanDemo {

	public static void main(String[] args) {
		Fan crompton = new Fan();
		
		String name = "Crompton";
		String coil = "Aluminium";
		int wings = 3;
		
		crompton.switchOn(name,coil,wings);
		crompton.switchoff();

	}

}
