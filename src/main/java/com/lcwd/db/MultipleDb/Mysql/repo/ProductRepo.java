package com.lcwd.db.MultipleDb.Mysql.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.lcwd.db.MultipleDb.Mysql.entity.Product;

/**
 * Spring Data repository for {@link Product}; backed by the MySQL datasource.
 */
public interface ProductRepo extends JpaRepository<Product,Integer>{

	// Derived query: finds a product by its exact name
	Product findByName(String title); 

}
