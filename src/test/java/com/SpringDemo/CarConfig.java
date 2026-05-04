package com.SpringDemo;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;

@Configuration
@ComponentScan("com.SpringDemo")
@PropertySource("classpath:Car.properties")
public class CarConfig {

}
