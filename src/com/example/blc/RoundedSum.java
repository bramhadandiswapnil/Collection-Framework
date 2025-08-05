/*Program-4
Define a method which returns the sum of three rounded numbers. If the right most digit of the number is less than 5, then round off its value to the previous multiple of 10 otherwise if the right most digit of the number is greater or equal to 5, and then round off to the next multiple of 10. 
Write the method with the following specifications: 
Name of the BLC class:RoundedSum
Name of method: sumOfRoundedValues() 
Access Modifier : public, static
Arguments: three argument of type integer
Return type: an integer value 
For example
If a = 23, b = 34, c = 66
   20 + 30 + 70 = 120
Note:Don't use any control statements and looping statements

Create an ELC class Main to test the application*/
package com.example.blc;

public class RoundedSum {
       public static int sumOfRoundedValues(int n,int m,int o) {
    	   int result = (n % 10 >= 5) ? ((n / 10 + 1) * 10) : ((m / 10) * 10);
    	   int result1 = (m % 10 >= 5) ? ((m / 10 + 1) * 10) : ((m / 10) * 10);
    	   int result2 = (o % 10 >= 5) ? ((o / 10 + 1) * 10) : ((o / 10) * 10);
    	   
    	   int endres = result + result1 + result2;

    	   return endres;
       }
}
