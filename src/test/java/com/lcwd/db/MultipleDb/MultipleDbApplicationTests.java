package com.lcwd.db.MultipleDb;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.lcwd.db.MultipleDb.Mysql.entity.Product;
import com.lcwd.db.MultipleDb.Mysql.repo.ProductRepo;
import com.lcwd.db.MultipleDb.Oracle.entity.User;
import com.lcwd.db.MultipleDb.Oracle.repo.UserRepo;

/**
 * Integration test that saves one Product (MySQL) and one User (Oracle) to show both
 * datasources working in the same application context. Requires both databases to be running.
 */
@SpringBootTest
class MultipleDbApplicationTests {

@Autowired
public UserRepo userRepo;

@Autowired
public ProductRepo productRepo;
	
	@Test
	public void dbtest() {
		
		System.out.println("Testing");
		
		User user =User.builder()
		
	
		.FirstName("Aquib ")
		.LastName("Jamal")
		.email("user@example.com")
		.build();
	
	
	Product product =Product.builder()
			.name("Apple iphone")
			.price(54000)
			.live(true)
			.description("This is Apple product")
			.build();

	
	productRepo.save(product);
	
	userRepo.save(user);
	
	System.out.println("Data saved !!!");
	
	
	
	}
	}
