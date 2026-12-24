package com.lcwd.db.MultipleDb.Mysql.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import jakarta.persistence.*;

/**
 * Product entity stored in the MySQL {@code products} table.
 */
@Entity
@Table(name="products")

@NoArgsConstructor

@AllArgsConstructor

@Getter

@Setter

@Builder

public class Product {
	
	@Id
	@GeneratedValue(strategy=GenerationType.AUTO)
	private int Id;
	
	private String name;
	
	private String description;
	
	private boolean live;
	
	private double price;
	

}
