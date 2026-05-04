package com.SpringDemo;

import org.springframework.stereotype.Component;

@Component("car")
public interface Car {
	
	String getDetails();
	String getEngineDetails();

}
