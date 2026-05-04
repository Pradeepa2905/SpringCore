package com.SpringDemo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;

@Component("audi")
@Scope("prototype")
public class Audi implements Car{

	Engine e;
	
	private String color;
	private int price;
	
	
	@Value("${color}")
	public String getColor() {
		return color;
	}

	public void setColor(String color) {
		this.color = color;
	}
    @Value("${price}")
	public int getPrice() {
		return price;
	}

	public void setPrice(int price) {
		this.price = price;
	}

	public Engine getE() {
		return e;
	}
	
	//if engine interface having two classes(rocketengine,jetengine) if we call engine details it will confuse which engine it have to call rocketengine
	//,or jetengine ,ambiguity will occur to mention that we have to use @Autowired and @Qualifier annotation
    @Autowired
	public void setE(@Qualifier("jetEngine")Engine e) {
		this.e = e;
	}

	@Override
	public String getDetails() {
		// TODO Auto-generated method stub
		return "audi";
	}

	@Override
	public String getEngineDetails() {
		// TODO Auto-generated method stub
		return e.getEngineDetails();
	}
	
	
	//init method
	
	
	@PostConstruct
	public void myStartUp()
	{
		System.out.println("Bean is Created");
	}
	
	@PreDestroy
	public void myStartUpEnd()
	{
		System.out.println("Bean is Ended ");
	}
	
	
//	public void defaultMethod()
//	{
//		System.out.println("Default init Method ");
//	}
//	public void destroyDefaultMethod()
//	{
//		System.out.println("Default destroy method closed");
//	}
	
}
