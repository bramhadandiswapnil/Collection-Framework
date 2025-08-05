package com.example.treeset;

public record Product(Integer pid, String pname) {

	public Product {

		try {
			if (pid < 0) {
				throw new IllegalArgumentException();
			}
		} catch (IllegalArgumentException e) {
			e.printStackTrace();
		}
	}
}
