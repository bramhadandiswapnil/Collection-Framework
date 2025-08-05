package com.example.predicate;
import java.util.Random;

import java.util.function.Supplier;

public class PasswordGenerator {

	public static void main(String[] args) {
		 String upper = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
		 String lower = "abcdefghijklmnopqrstuvwxyz";
		 String digits = "0123456789";
		 String special = "@#$%!&*";

		 String passwordStr = upper + lower + digits + special;
		 Random random = new Random();
		 
		 Supplier<String> passwordSupplier = () ->{ 
			 String password = "";
			for(int i = 0 ; i < 8; i++) {
				int index =  random.nextInt(passwordStr.length());
				password = password + passwordStr.charAt(index);
			}
		  return password;
		 };
		 System.out.println("Password is : "+passwordSupplier.get());
	}

}
