package com.in60minutes;

public class PetrolEngine implements Engine{

	@Override
	public int start() {
		System.out.println("Petrol Engine is started ...");
		return 1;
	}

}
