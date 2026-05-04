package com.SpringDemo;

import org.springframework.context.support.ClassPathXmlApplicationContext;

public class MyApp3 {
	
		
		public static void main(String[] args) {
			ClassPathXmlApplicationContext context = new ClassPathXmlApplicationContext("applicationContext.xml");
			
			Car bean = (Car) context.getBean("nano");
			String res = bean.getEngineDetails();
			System.out.println(res);
				
			
		}
	}


