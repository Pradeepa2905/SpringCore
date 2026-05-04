package com.SpringDemo;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class MyApp6 {
	public static void main(String[] args) {
		
		AnnotationConfigApplicationContext con = new AnnotationConfigApplicationContext(CarConfig.class);
		Car bean = con.getBean("audi",Car.class);
		System.out.println(bean.getDetails());
		con.close();
		
	}
	
}
