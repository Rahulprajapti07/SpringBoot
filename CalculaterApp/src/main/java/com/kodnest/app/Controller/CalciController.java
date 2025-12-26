package com.kodnest.app.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.kodnest.app.service.CalciService;

@Controller
@RequestMapping("/api")
public class CalciController {
	
	CalciService calciService;
	
	@Autowired
	public CalciController(CalciService calciService) {
		super();
		this.calciService = calciService;
	}

	@GetMapping("/")
	public String home() {
		return "home";
	}
	
	@PostMapping("/calculate")
	public String calculate(@RequestParam("num1") double n1,@RequestParam("num2") double n2,@RequestParam("operation") String operation, Model m) {
		
		double result = 0;
		
		switch(operation){
		case "add":
			result = calciService.add(n1,n2);
			break;
			
		case "sub":
			result = calciService.substra(n1, n2);
			break;
		case "mul":
			result = calciService.multy(n1, n2);
			break;
			
		case "div":
			if(n2 != 0) {
				result = calciService.divide(n1, n2);
			} else {
				m.addAttribute("error","Divisn of zero is not allowed");
				m.addAttribute("num1", n1);
				m.addAttribute("num2", n2);
				return "result";
			}
			break;
			
		default:
			m.addAttribute("error", "Invalid Opration");
			return "result";
		}
		
		m.addAttribute("num1", n1);
		m.addAttribute("num2", n2);
		m.addAttribute("operation", operation);
		m.addAttribute("result", result);
		return "result";
	}
}
