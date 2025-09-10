package com.udemy.microservices.currencyexchangeservice.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;

@RestController
@RequestMapping("/currency-exchange")
public class CurrencyExchangeController {

	@Autowired
	Environment environment;
	
	@Autowired
	ExchangeRateRepository exchangeRateRepository;
	
	Logger l = LoggerFactory.getLogger(this.getClass());

	@GetMapping("/from/{from}/to/{to}")
	public ExchangeRate convertCurrencyDetail(@PathVariable String from, @PathVariable String to) {

		ExchangeRate r =  exchangeRateRepository.findByCurFromAndCurTo(from, to);
		r.setEnvironment(environment.getProperty("server.port"));
		l.info(environment.getProperty("server.port"));
		return r;
				
	}
	@PostMapping("/insert")
	public ResponseEntity<ExchangeRate> insertCurrencyExchange(@RequestBody ExchangeRate e){
		exchangeRateRepository.save(e);
		return new ResponseEntity<ExchangeRate>(e,HttpStatus.OK);
	}
	

	@GetMapping("/rates")
	public ExchangeRate convertCurrencyDetail(@RequestParam(name = "from") String from) {
		ExchangeRate r =  exchangeRateRepository.findByCurFromAndCurTo(from, "INR");
		r.setEnvironment(environment.getProperty("server.port"));
		l.info(r.toString());
		return r;
				
	}
}
