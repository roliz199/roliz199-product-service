package com.example.demo.models;

import java.math.BigDecimal;

import lombok.Data;


@Data
public class Response {	


	private String claveProducto;

	private String nombreProducto;

	private BigDecimal precio;

	private String indicadorVigencia;
	
	private int stock;

}
