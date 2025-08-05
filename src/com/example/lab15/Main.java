package com.example.lab15;

public class Main {

	public static void main(String[] args) {
		Animal lion = new Lion();
		lion.roam();
		getAnimal(lion);
		
		Animal dog = new Dog();
		dog.roam();
		getAnimal(dog);
	}
	
	public static void getAnimal(Animal animal) {
		
		if(animal instanceof Lion) 
		{
			Lion lion = (Lion)animal;//old technique
			lion.roar();
		}
		
		if(animal instanceof Dog dog) //new technique
		{
			dog.bark();
		}
	}

}
