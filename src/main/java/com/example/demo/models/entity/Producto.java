package com.example.demo.models.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "PRODUCTOS")
@Data
public class Producto {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "ID_TECNICO")
	private Long idTecnico;

	@Column(name = "IDENTIFICADOR_NEGOCIO")
	private String identificadorNegocio;

	@Column(name = "CLAVE_PRODUCTO")
	private String claveProducto;

	@Column(name = "NOMBRE_PRODUCTO")
	private String nombreProducto;

	@Column(name = "PRECIO")
	private BigDecimal precio;

	@Column(name = "INDICADOR_VIGENCIA")
	private String indicadorVigencia;

	@Column(name = "FECHA_REGISTRO")
	private LocalDateTime fechaRegistro;

	@Column(name = "USUARIO_AUDITOR")
	private String usuarioAuditor;
	
	@Column(name = "STOCK")
	private int stock;
}
