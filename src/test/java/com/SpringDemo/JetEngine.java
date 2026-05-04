package com.SpringDemo;

import org.springframework.stereotype.Component;

@Component("jetEngine")
public class JetEngine implements Engine{
	

	@Override
	public String getEngineDetails() {
		// TODO Auto-generated method stub
		return "Jet Engine is good";
	}

}
