package com.SpringDemo;

import org.springframework.context.support.ClassPathXmlApplicationContext;
import org.springframework.stereotype.Component;

//@Component("myapp")
public class MyApp2 {
	
	public static void main(String[] args) {
		ClassPathXmlApplicationContext context = new ClassPathXmlApplicationContext("AnootaionApplicationContext.xml");
		
		//Car bean = (Car) context.getBean("audi");
		//Car bean = (Car) context.getBean("audi");
		//String res = bean.getEngineDetails();
		Audi car=(Audi) context.getBean("audi");
		//System.out.println(bean.getEngineDetails());
		//System.out.println(bean.getDetails());
		System.out.println(car.getColor());
		System.out.println(car.getPrice());
		
	context.close();
		 
	}
	
}
