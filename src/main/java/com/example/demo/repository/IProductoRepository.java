package com.example.demo.repository;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;


import com.example.demo.models.entity.Producto;

@Repository
public interface IProductoRepository extends JpaRepository<Producto, Long> {

	@Query(value="""
			select * 
			from PRODUCTOS 
			WHERE CLAVE_PRODUCTO = :clave			
			""",nativeQuery = true)
	List<Producto> consultaClave (@Param("clave") String clave);
	
	@Query(value="""
			select * 
			from PRODUCTOS 
			where NOMBRE_PRODUCTO = :nombre			
			""", nativeQuery = true)
	List<Producto> consultaNombre (
			@Param("nombre") String nombre);
	
	@Query(value="select * from PRODUCTOS where PRECIO BETWEEN :min AND :max", nativeQuery = true)
	List<Producto> consultaRango (
			@Param("min") BigDecimal min, 
			@Param("max") BigDecimal max);
}
