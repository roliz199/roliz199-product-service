package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.models.RequestConsulta;
import com.example.demo.models.RequestCreate;
import com.example.demo.models.Response;
import com.example.demo.service.IProductoService;

@CrossOrigin(origins = "http://localhost:4200")
@RestController
public class ProductoController {
	
	@Autowired
	private IProductoService service;

	@GetMapping("/consultaTodo")
	public ResponseEntity <List<Response>>Listar(){
		List<Response> product= service.listarTodo();
		return new ResponseEntity<>(product, HttpStatus.OK);		
	}
	
	@PostMapping("/consulta")
	public ResponseEntity <List<Response>>Consulta(@RequestBody RequestConsulta request){
		List<Response> product= service.Consulta(request);
		return new ResponseEntity<>(product, HttpStatus.OK);		
	}
	
	@PostMapping("/crear")
	public ResponseEntity<Void>Crear(@RequestBody RequestCreate request){
		service.Crear(request);
		return new ResponseEntity<>(HttpStatus.CREATED);
	}
	
	@PatchMapping("/actualizar/{id}")
	public ResponseEntity<Void>Actualizar(@PathVariable long id, @RequestBody RequestCreate request){
		service.Actualizar(id, request);
		return new ResponseEntity<Void>(HttpStatus.OK);
		
	}
	
}
