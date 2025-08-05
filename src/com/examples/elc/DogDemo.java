package com.examples.elc;

import com.example.lab_day3.Dog;

public class DogDemo {

	public static void main(String[] args) {
		Dog tommy = new Dog();
		tommy.name = "Tommy";
		tommy.height =2.2;
		tommy.age = 3;
		
		tommy.getDogInformation();
		tommy.bark();
		

	}

}
