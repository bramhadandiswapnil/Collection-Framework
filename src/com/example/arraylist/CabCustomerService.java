package com.example.arraylist;

import java.util.ArrayList;
//import java.util.Iterator;

public class CabCustomerService {

	private ArrayList<CabCustomer> c = new ArrayList<>();

	public void addCabCustomer(CabCustomer cust) {
			c.add(cust);
			System.out.println("Customer added..");
//		
	}

	public int isFirstCustomer(CabCustomer cust) {
//		for (int i = 0; i < c.size(); i++) {
//			for (int j = i + 1; j < c.size(); j++) {
//				if (c.get(i).getPhone() == c.get(j).getPhone()) {
//					return true;
//				}
//			}
//		}
//		return false;
		int count =0;
		for(CabCustomer x : c) {
			if(x.getPhone().equals(cust.getPhone())) {
				count++;
			}
		}
		return count;
	}

	public int calculateBill() {
		
		for (CabCustomer x : c) {
			if(isFirstCustomer(x)==1) {
				return 0;
			}
		    else if (x.getDistance() <= 4) {
				return 80;
			} else if (x.getDistance() > 4) {
				return 80 + x.getDistance() * x.getDistance();
			}
		}
		return 0;
	}

	public void printBill(CabCustomer x ) {
			System.out.println(x.getCustomerName() + " Please pay your bill of " + calculateBill());
	}

}
