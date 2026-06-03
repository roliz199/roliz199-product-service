package com.example.demo.util;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Component;

import com.example.demo.models.Response;
import com.example.demo.models.entity.Producto;

@Component
public class Util {

	private static final String PREFIJO1 = "PRD";
	private static final String PREFIJO2 = "PRE";
	private static final String PREFIJO3 = "PRF";

	public String generarFolio() {

		LocalDateTime now = LocalDateTime.now();

		String fechaHora = now.format(DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss"));

		return PREFIJO2 + "-" + fechaHora;
	}

	public List<Response> mapResponseList(List<Producto> productos) {

		if (productos == null || productos.isEmpty()) {
			return Collections.emptyList();
		}

		return productos.stream().map(this::mapResponse).collect(Collectors.toList());
	}

	public Response mapResponse(Producto product) {
		Response resp = new Response();
		resp.setClaveProducto(product.getClaveProducto());
		resp.setNombreProducto(product.getNombreProducto());
		resp.setPrecio(product.getPrecio());
		resp.setIndicadorVigencia(product.getIndicadorVigencia());
		resp.setStock(product.getStock());
		return resp;
	}

}
