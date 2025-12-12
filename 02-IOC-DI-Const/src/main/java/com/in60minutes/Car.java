package com.in60minutes;

public class Car {
	
	private Engine eng;
	
	public Car() {
		System.out.println("Car constructor ...");
	}
	
	public void setEng(Engine eng) {
		System.out.println("setEng () Constructor ...");
		this.eng=eng;
	}
	
	public Car(Engine eng) {
		System.out.println("Car constructor ...");
		this.eng=eng;
	}
	
	public void drive() {
		int start = eng.start();
		
		if(start >= 1) {
			System.out.println("Journy Started ...");
		}else {
			System.out.println("Engine got some Problem ....");
		}
	}
	
	

}
