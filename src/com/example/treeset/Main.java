package com.example.treeset;

import java.util.Scanner;
import java.util.TreeSet;

public class Main {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		TreeSet<Product> pt = new TreeSet<>((p1,p2)->Integer.compare(p1.pid(), p2.pid()));
		TreeSet<Product> p = new TreeSet<>((p1,p2)->Integer.compare(p2.pid(), p1.pid()));
		TreeSet<Product> pro = new TreeSet<>((p1,p2)->p1.pname().compareTo(p2.pname()));
		TreeSet<Product> pTree = new TreeSet<>((p1,p2)->p2.pname().compareTo(p1.pname()));
		pt.add(new Product(17,"Camera")) ;
		pt.add(new Product(11,"Mobile"));
		pt.add(new Product(9,"Laptop"));
		p.addAll(pt);
		pro.addAll(pt);
		pTree.addAll(pt);
		
		pt.forEach(System.out::println);
		System.out.println();
		p.forEach(System.out::println);
		System.out.println();
		pro.forEach(System.out::println);
		System.out.println();
		pTree.forEach(System.out::println);
		sc.close();
		

	}

}
