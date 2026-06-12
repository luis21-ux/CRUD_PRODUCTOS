package com.example.Productos.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.Productos.dao.dominio.Productos;

public interface IProductosDao extends JpaRepository<Productos, Integer>{

	
	List<Productos> findByAreaIgnoreCase(String area);
	
	Productos findByNombreIgnoreCase(String nombre);
}
