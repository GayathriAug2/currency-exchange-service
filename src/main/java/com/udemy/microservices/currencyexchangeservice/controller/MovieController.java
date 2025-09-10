package com.udemy.microservices.currencyexchangeservice.controller;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/movies")
@CrossOrigin(origins = "*")
public class MovieController {

	@GetMapping("/all")
	public List<Movie> getAllMovies() {
		System.out.println("Called get");
		return Movie.getAllMovies();
				
	}
	
}
