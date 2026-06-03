package com.example.demo.service;

import java.util.List;

import com.example.demo.models.RequestConsulta;
import com.example.demo.models.RequestCreate;
import com.example.demo.models.Response;


public interface IProductoService {

	
	public List<Response> listarTodo();
		
	public List<Response> Consulta(RequestConsulta consulta);
	
	public void Crear(RequestCreate request);
	
	public void Actualizar(long id, RequestCreate request);
	
	
}
