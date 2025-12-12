package com.in60minutes;

import org.springframework.beans.factory.DisposableBean;
import org.springframework.beans.factory.InitializingBean;

public class Bike implements InitializingBean, DisposableBean{

	public Bike() {
		System.out.println("Bike :: Constructor ....");
	}

	@Override
	public void afterPropertiesSet() throws Exception {
		// TODO Auto-generated method stub
		
		System.out.println("Bike is started ....");
		
	}
	public void doRide() {
		System.out.println("Bike is moving ....");
	
	}
	
	@Override
	public void destroy() throws Exception {
		// TODO Auto-generated method stub
		System.out.println("Bike is stop ....");
		
	}

}
