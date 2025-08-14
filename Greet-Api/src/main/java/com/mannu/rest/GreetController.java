package com.mannu.rest;

import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import com.mannu.inter.WelcomeApiClient;

@RestController
public class GreetController {
	
	@Autowired
	private WelcomeApiClient client;

	@GetMapping("/greet/{name}")
	public String getGreetMessage( @PathVariable String name) {
		
		
		LocalDateTime lt = LocalDateTime.now();
		String msg = client.invokeWelcomeMsg();
		int hour = lt.getHour();
		if(hour>=6 && hour<12)
			return "Good Morning : " + name.toUpperCase().concat(" " +msg);
		
		else if(hour>=12 && hour<15)
			return "Good Afternoon : " + name.toUpperCase().concat(" " +msg);
		
		else if(hour>=15 && hour<20)
			return "Good Evening : " + name.toUpperCase().concat(" " +msg);
		
		else
			return "Good Night : " + name.toUpperCase().concat(" " +msg);
	}
}
