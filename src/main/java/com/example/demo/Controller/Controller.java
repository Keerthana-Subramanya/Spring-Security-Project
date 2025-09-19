package com.example.demo.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Controller {
	
	@GetMapping("/get")
	public String get()
	{
		return "Hello welcome to Spring Security";
	}
	@GetMapping("/bye")
	public String bye()
	{
		return "GET LOST";
	}
}
