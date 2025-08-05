package com.example.map;

import java.util.HashMap;
import java.util.WeakHashMap;

record Product(Integer id,String name) {
	
}

public class WeakHashMapKeys {

	public static void main(String[] args) throws InterruptedException {
		Product p1 = new Product(17,"Camera");
		HashMap<Product,String> hm = new HashMap<>();
		hm.put(p1,"");
		System.out.println(hm);
		p1=null;
		System.gc();
		Thread.sleep(3000);
		System.out.println(hm);
		
		System.out.println("=========================");
		Product p2 = new Product(17,"Camera");
		WeakHashMap<Product,String> w = new WeakHashMap<>();
		w.put(p2,"");
		System.out.println(w);
		p2=null;
		System.gc();
		Thread.sleep(3000);
		System.out.println(w);
		
	}
}
