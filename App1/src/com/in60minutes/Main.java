package com.in60minutes;

import java.lang.reflect.Field;

public class Main {

	public static void main(String[] args) throws Exception {
		
		/*
		 * Car car = new Car(); car.setEng(new PetrolEngine()); car.drive();
		 */
		
		Class<?> clz = Class.forName("com.in60minutes.Car");
		Field engField = clz.getDeclaredField("eng");
		
		engField.setAccessible(true);
		Object obj =clz.newInstance();
		Car car = (Car)obj;
		engField.set(obj, new DieselEngine());
		car.drive();
		
		

	}

}
