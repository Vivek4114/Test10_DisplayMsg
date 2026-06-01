package com.nit.controller;

import java.util.Map;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;

import com.nit.entity.Employee;

@Controller
public class WelcomeController {
	
	
	@GetMapping("/")
	public String fromView() {
		
		return "form";
	}
	
	
	
	@GetMapping("/view")
	public String showMessage(@ModelAttribute Employee emp, Map<String, Object> map) {
		map.put("name",emp.getName());
		map.put("msg",emp.getMsg());
		return "welcome";
		
	}

}
