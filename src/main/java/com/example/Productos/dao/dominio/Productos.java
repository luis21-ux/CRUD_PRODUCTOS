package com.example.Productos.dao.dominio;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name= "PRODUCTOS_BD")
@Data
public class Productos {

	@Id
	private Integer id;
	private String nombre;
	private String area;
	private double precio;
	private Integer stock;

}
