package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.models.ExcelResponse;
import com.example.demo.models.Response;
import com.example.demo.service.IGenerarExcel;

@RestController
public class ReporteController {

	@Autowired
    private IGenerarExcel generarExcel;

	@PostMapping("/generaExcel")
	public ExcelResponse exportar(@RequestBody List<Response> product) {
		return generarExcel.generarExcel(product);
	}
	
}
