package com.in60minutes;

public class Car {

	private Engine eng;

	/*
	 * public void setEng(Engine eng) { this.eng = eng; }
	 */

	/*
	 * public Car(Engine eng) { this.eng=eng; }
	 */

	public void drive() {

		int start = eng.start();

		if (start >= 1) {
			System.out.println("Journy Started ...");
		} else {
			System.out.println("Engine in trouble ...");
		}
	}

}
