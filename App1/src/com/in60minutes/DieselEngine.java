package com.in60minutes;

public class DieselEngine implements Engine {

	@Override
	public int start() {
		System.out.println("Diesel Engine is started ...");
		return 1;
	}

}
