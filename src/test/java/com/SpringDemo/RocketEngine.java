package com.SpringDemo;

import org.springframework.stereotype.Component;

@Component("rocketengine")
public class RocketEngine implements Engine {
	
	public String getEngineDetails() {
		return "Rocket Engine is More Powerfull";
	}

}
