package com.example.Productos.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.example.Productos.dao.IProductosDao;
import com.example.Productos.dao.dominio.Productos;

@Service
public class ProductosService implements IProductosService {

	@Autowired
	private IProductosDao dao;
	@Override
	public Productos guardar(Productos p) {
		
		return dao.save(p);
	}

	@Override
	public Productos editar(Productos p) {
		
		return dao.save(p);
	}

	@Override
	public Productos buscar(int id) {
		
		return dao.findById(id).orElse(null);
	}

	@Override
	public void eliminar(int id) {
		dao.deleteById(id);
		
	}

	@Override
	public List<Productos> Listar() {
		
		return dao.findAll(Sort.by(Sort.Direction.DESC,"id"));
	}
	
	public Productos buscarPorNombre(String nombre) {
		return dao.findByNombreIgnoreCase(nombre);
	}
	
	public List<Productos> buscarPorArea(String area){
		return dao.findByAreaIgnoreCase(area);
	}

}
