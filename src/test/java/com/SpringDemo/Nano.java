package com.SpringDemo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component("nano")
public class Nano implements Car{
	
Engine e;
    @Autowired
	Nano(@Qualifier("jetEngine")Engine e)
	{
		this.e=e;
	}
	
	public String getDetails() {
		return "Nano";
	}
	
	public String getEngineDetails() {
		return e.getEngineDetails();
	}

}
