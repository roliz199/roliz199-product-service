package com.example.demo.service;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.exception.custom.ResourceNotFoundException;
import com.example.demo.models.RequestConsulta;
import com.example.demo.models.RequestCreate;
import com.example.demo.models.Response;
import com.example.demo.models.entity.Producto;
import com.example.demo.repository.IProductoRepository;
import com.example.demo.util.Util;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class ProductoService implements IProductoService {

	@Autowired
	private IProductoRepository productoRepo;

	@Autowired
	Util util;

	@Override
	public List<Response> Consulta(RequestConsulta consulta) {
		// TODO Auto-generated method stub
		String clave = consulta.getClaveProducto();
		List<Producto> productos = null;
		
		if (clave != null && !clave.isBlank()) {
			log.info("Consulta por clave");
			productos = productoRepo.consultaClave(clave);
		} else if (consulta.getNombreProducto() != null && !consulta.getNombreProducto().isBlank()) {

			log.info("Consulta por nombre");
			productos = productoRepo.consultaNombre(consulta.getNombreProducto());
		} else if (consulta.getPrecioMin() != null && consulta.getPrecioMax() != null) {

			log.info("Consulta por rango de precio");
			productos = productoRepo.consultaRango(consulta.getPrecioMin(), consulta.getPrecioMax());
		}

		return util.mapResponseList(productos);
	}

	@Override
	public void Crear(RequestCreate request) {
		// TODO Auto-generated method stub
		LocalDateTime now = LocalDateTime.now();

		Producto product = new Producto();
		product.setIdentificadorNegocio(util.generarFolio());
		product.setClaveProducto(request.getClaveProducto());
		product.setNombreProducto(request.getNombreProducto());
		product.setPrecio(request.getPrecio());
		product.setIndicadorVigencia(request.getIndicadorVigencia());
		product.setFechaRegistro(now);
		product.setStock(request.getStock());
		product.setUsuarioAuditor("ADMIN");

		productoRepo.save(product);
	}

	@Override
	public void Actualizar(long id, RequestCreate request) {
		// TODO Auto-generated method stub
		Producto product = productoRepo.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Usuario no encontrado con id: " + id));
		
		if (!Objects.equals(request.getClaveProducto(), product.getClaveProducto())) {
			product.setClaveProducto(request.getClaveProducto());
		}

		if (!Objects.equals(request.getNombreProducto(), product.getNombreProducto())) {
			product.setNombreProducto(request.getNombreProducto());
		}

		if (!Objects.equals(request.getPrecio(), product.getPrecio())) {
			product.setPrecio(request.getPrecio());
		}

		if (!Objects.equals(request.getIndicadorVigencia(), product.getIndicadorVigencia())) {
			product.setIndicadorVigencia(request.getIndicadorVigencia());
		}
		productoRepo.save(product);
	}

	@Override
	public List<Response> listarTodo() {
		// TODO Auto-generated method stub
		List<Producto> productos = null;
		productos = productoRepo.findAll();
		
		for (Producto producto : productos) {
			System.out.println("nombre producto: " + producto.getNombreProducto());
		}
		return util.mapResponseList(productos);
	}

}
