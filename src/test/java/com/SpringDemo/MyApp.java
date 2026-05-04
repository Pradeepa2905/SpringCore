package com.SpringDemo;

import org.springframework.context.support.ClassPathXmlApplicationContext;
import org.springframework.stereotype.Component;

@Component("myapp")
public class MyApp {
	
	public static void main(String[] args) {
		ClassPathXmlApplicationContext context = new ClassPathXmlApplicationContext("AnnotationApplicationContext.xml");
		
		Audi bean =  context.getBean("audi",Audi.class);
		Audi bean1 =  context.getBean("audi",Audi.class);
		
		System.out.println(bean);	
		System.out.println(bean1);	
		
		//String carres=bean.getDetails();
//		String res = bean.getEngineDetails();
//	    System.out.println(res);
		//System.out.println(carres);
		//System.out.println(bean.getPrice());
		//System.out.println(bean.getColor());
				
		
	}

}
