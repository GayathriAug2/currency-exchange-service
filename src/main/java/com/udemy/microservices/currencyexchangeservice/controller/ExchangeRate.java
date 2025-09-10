package com.udemy.microservices.currencyexchangeservice.controller;

import java.math.BigDecimal;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;


@Entity
@Table(name="exchange_rate")
public class ExchangeRate {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long cur_id;
	@Column(name = "cur_from")
    private String curFrom;
	@Column(name = "cur_to")
    private String curTo;
	
    private BigDecimal exchange_rate;
    @Transient
    private String environment;
    
	public ExchangeRate(Long cur_id, String cur_from, String cur_to, BigDecimal exchange_rate, String environment) {
		super();
		this.cur_id = cur_id;
		this.curFrom = cur_from;
		this.curTo = cur_to;
		this.exchange_rate = exchange_rate;
		this.environment = environment;
	}
	public Long getCur_id() {
		return cur_id;
	}
	public void setCur_id(Long cur_id) {
		this.cur_id = cur_id;
	}
	
	public ExchangeRate() {
		super();
	}
	public String getCurFrom() {
		return curFrom;
	}
	public void setCurFrom(String curFrom) {
		this.curFrom = curFrom;
	}
	public String getCurTo() {
		return curTo;
	}
	public void setCurTo(String curTo) {
		this.curTo = curTo;
	}
	public BigDecimal getExchange_rate() {
		return exchange_rate;
	}
	public void setExchange_rate(BigDecimal exchange_rate) {
		this.exchange_rate = exchange_rate;
	}
	public String getEnvironment() {
		return environment;
	}
	public void setEnvironment(String environment) {
		this.environment = environment;
	}
    
    
	
    
}
