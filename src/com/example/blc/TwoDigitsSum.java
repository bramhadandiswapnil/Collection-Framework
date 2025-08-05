/*Program-1
Define a method which returns the sum of digits of the given two digit number.
Write the method with the following specifications: 
Name of the BLC class:TwoDigitsSum
Name of method: getSumOfDigits()
Access Modifier : public, static
Arguments: one argument of type integer
Return type: an integer value
For example,
If the given value is 34, return 7

Create an ELC class Main with main method to test the application*/
package com.example.blc;

public class TwoDigitsSum {
      public static void getSumOfDigits(int num) {
    	  int sum = num / 10 + num % 10;
    	  System.out.println("Sum of digits: "+sum);
      }
}
