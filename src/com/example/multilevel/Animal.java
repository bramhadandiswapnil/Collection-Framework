/*Assignment 01 :
---------------
Develop one program on Multi-level Inheritance with following requirements :

Animal => Mammal => Dog [Multi-level Inheritance]

Create a BLC class called Animal.

Attributes/Properties: No properties

Constructor:
No Constructor 

Methods:

public void eat() : Method to print that "Animal is eating"

Create Another BLC class Mammal which is the sub class of Animal.

Attributes/Properties: No properties

Constructor:
No Constructor 

Methods:

public void walk() : Method to print that "Mammal is walking"


Create Another class Dog which is the sub class of Mammal.

Attributes/Properties: No properties

Constructor:
No Constructor 

Methods:

public void bark() : Method to print that "Dog is barking"


Create an ELC class MultilevelInheritance which contains main method, Create the Object for more specialized class and call the behavior.*/
package com.example.multilevel;

public class Animal {

	public void eat() {
		System.out.println("Animal is eating");
	}
}
