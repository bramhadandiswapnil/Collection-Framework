/*Assignment 03 :
---------------
Design a Book printing System

Create a class  Book (BLC Class)

Attributes/Properties :[private access modifier for all the fields]

Name		     data type 
-------		      -----------
title                 :String
author       	      :author
price 		      :double

Implement a parameterized constructor to initialize all the fields

Methods :
Genearte toString() method to print object properties.

Method Name		:applyDiscount(double discountPercentage)
Return type		:void
Acess modifier	        :public


Take Main class (ELC Class) which having in main method  and execute the main method


Test Cases :
--------------

Test Case 1:
 Applying Invalid Discount (Negative)

Error: Invalid discount percentage.
Title: 1984
Author: George Orwell
Price: 14.391

Test Case 2: Creating Book with Negative Price
Title: Negative Price Book
Author: No Author
Price: -5.0
*/
package com.example.lab_day6;

public class Book {

	String title;
	String auther;
	double price;
	
	public Book(String title,String auther,double price){
		this.title = title;
		this.auther = auther;
		this.price = price;
	}
	
}
