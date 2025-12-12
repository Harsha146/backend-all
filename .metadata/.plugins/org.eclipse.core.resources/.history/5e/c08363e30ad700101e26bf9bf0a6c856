package com.in60minutes.main;

import org.springframework.beans.factory.BeanFactory;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.in60minutes.Car;

public class main {
	public static void main(String[] args) {
		
	
		ApplicationContext ctx = new ClassPathXmlApplicationContext("Beans.xml");
		Car bean = ctx.getBean(Car.class);
		bean.drive();
	}

}
