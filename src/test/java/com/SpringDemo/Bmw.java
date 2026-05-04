package com.SpringDemo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component("bmw")
public class Bmw implements Car{
	
	Engine e;
	
	@Autowired
	Bmw(@Qualifier("rocketengine")Engine e)
	{
		this.e=e;
	}
	
	public String getDetails() {
		return "Bmw";
	}
	
	public String getEngineDetails() {
		return e.getEngineDetails();
	}
	
	
	

	

}
