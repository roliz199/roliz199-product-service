package com.example.demo.models;

import java.math.BigDecimal;

import lombok.Data;

@Data
public class RequestConsulta {

	private String nombreProducto;

	private String claveProducto;
	
	private BigDecimal precioMin;

	private BigDecimal precioMax;
}
