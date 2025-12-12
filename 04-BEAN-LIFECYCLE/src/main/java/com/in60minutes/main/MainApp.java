package com.in60minutes.main;

import org.springframework.context.ApplicationContext;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.in60minutes.Bike;
import com.in60minutes.Motar;

public class MainApp {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ApplicationContext ctx = new ClassPathXmlApplicationContext("Beans.xml");
		/*
		 * Motar m = ctx.getBean(Motar.class); m.doWork();
		 * 
		 * ConfigurableApplicationContext ctx1 = (ConfigurableApplicationContext)ctx;
		 * ctx1.registerShutdownHook();
		 */
		
		Bike b = ctx.getBean(Bike.class);
		b.doRide();
		
		ConfigurableApplicationContext ctx1 = (ConfigurableApplicationContext)ctx;
		 ctx1.registerShutdownHook();
	}

}
