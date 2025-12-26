package com.kodnest.app.service;

import org.springframework.stereotype.Service;

@Service
public class CalciService {
	
	
	public double add(double n1, double n2) {
		return n1 + n2;
	}
	
	public double substra(double n1, double n2) {
		return n1 - n2;
	}
	public double multy(double n1, double n2) {
		return n1 * n2;
	}
	public double divide(double n1, double n2) {
		if(n2 == 0) {
			throw new ArithmeticException("Division of zero is not alow");
		}
		
		return n1 / n2;
	}
}
