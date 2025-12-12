package com.in60minutes;

public class DieselEngine implements Engine {

	public DieselEngine() {
		System.out.println("Diesel Engine :: Constructor");
	}
	
	@Override
	public int start() {
		System.out.println("Diesel engine started...");
		return 1;
	}

}
