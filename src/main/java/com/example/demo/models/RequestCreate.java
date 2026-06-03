package com.example.demo.models;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.Data;

@Data
public class RequestCreate {


	@JsonProperty(value = "CLAVE_PRODUCTO")
	private String claveProducto;

	@JsonProperty(value = "NOMBRE_PRODUCTO")
	private String nombreProducto;

	@JsonProperty(value = "PRECIO")
	private BigDecimal precio;

	@JsonProperty(value = "INDICADOR_VIGENCIA")
	private String indicadorVigencia;

	@JsonProperty(value = "FECHA_REGISTRO")
	private LocalDateTime fechaRegistro;

	@JsonProperty(value = "STOCK")
	private int stock;

	@JsonProperty(value = "USUARIO_AUDITOR")
	private String usuarioAuditor;
}
