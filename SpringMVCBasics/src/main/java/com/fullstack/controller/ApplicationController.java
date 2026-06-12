package com.fullstack.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/")
public class ApplicationController {
	
	@GetMapping
	public String sayHello(ModelMap map) {
		map.addAttribute("msg", "Welcome to Full Stack Java Developer, Pune");
		
		return "welcome";
		
	}
	
	@GetMapping("/services")
	public String sayServices(ModelMap map) {
		map.addAttribute("msg", "SOFTWARE DEVELOPMENT | MOBILE APP DEVELOPMENT SERVICES");
		
		return "welcome";
		
	}

}
