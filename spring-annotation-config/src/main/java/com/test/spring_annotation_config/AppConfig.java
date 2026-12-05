package com.test.spring_annotation_config;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration  //Indicates that this class provides configuration to Spring
@ComponentScan(basePackages = "com.test") //Searches the specified packages, idettifies
//component classes and registers their beans in the container
public class AppConfig {
	
	

}
