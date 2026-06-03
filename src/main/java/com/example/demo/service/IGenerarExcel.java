package com.example.demo.service;

import java.util.List;

import com.example.demo.models.ExcelResponse;
import com.example.demo.models.Response;

public interface IGenerarExcel {
	
	 public ExcelResponse generarExcel(List<Response> productos);

}
