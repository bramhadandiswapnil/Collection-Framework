package com.example.lab19;

public interface ObjectCreator<T,U,R> {

	Object create(int id, String name);
}
