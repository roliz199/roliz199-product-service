package com.example.demo.service;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.stereotype.Service;

import com.example.demo.models.ExcelResponse;
import com.example.demo.models.Response;

import java.io.ByteArrayOutputStream;
import java.util.Base64;
import java.util.List;

@Service
public class ExcelService implements IGenerarExcel {

	@Override
	public ExcelResponse generarExcel(List<Response> productos) {

		try (Workbook workbook = new XSSFWorkbook()) {

			Sheet sheet = workbook.createSheet("Productos");

			// Encabezados
			Row header = sheet.createRow(0);
			header.createCell(0).setCellValue("Clave");
			header.createCell(1).setCellValue("Nombre");
			header.createCell(2).setCellValue("Precio");

			// Datos
			int rowNum = 1;

			for (Response p : productos) {
				Row row = sheet.createRow(rowNum++);

				row.createCell(0).setCellValue(p.getClaveProducto());
				row.createCell(1).setCellValue(p.getNombreProducto());
				row.createCell(2).setCellValue(p.getPrecio().doubleValue());
			}

			// Convertir a bytes en memoria
			ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
			workbook.write(outputStream);

			byte[] bytes = outputStream.toByteArray();

			// Base64
			String base64 = Base64.getEncoder().encodeToString(bytes);

			return new ExcelResponse(200, "Reporte generado correctamente", "productos.xlsx", base64);

		} catch (Exception e) {
			throw new RuntimeException("Error al generar Excel: " + e.getMessage());
		}

	}

}
