package com.in60minutes.main;


import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.in60minutes.Car;
import com.in60minutes.DieselEngine;

public class main {
	public static void main(String[] args) {
		
	
		ApplicationContext ctx = new ClassPathXmlApplicationContext("Beans.xml");
		
		/* Car bean = ctx.getBean(Car.class); bean.drive(); */
		 
		
		 DieselEngine de = ctx.getBean(DieselEngine.class);
		 System.out.println(de.hashCode());
		 
		 DieselEngine de1 = ctx.getBean(DieselEngine.class);
		 System.out.println(de1.hashCode());
		 
	}

}
