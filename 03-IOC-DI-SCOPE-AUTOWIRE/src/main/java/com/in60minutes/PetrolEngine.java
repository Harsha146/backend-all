package com.in60minutes;

public class PetrolEngine implements Engine {
	
	public PetrolEngine() {
		System.out.println("Petrol Engine :: Constructor");
	}

	@Override
	public int start() {
		System.out.println("Petrol engine started...");
		return 1;
	}
	

}
