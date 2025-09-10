package com.udemy.microservices.currencyexchangeservice.controller;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ExchangeRateRepository extends JpaRepository<ExchangeRate, Long>{
		
	
	ExchangeRate findByCurFromAndCurTo(String curFrom, String curTo);
}
