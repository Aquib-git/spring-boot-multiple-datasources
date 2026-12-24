package com.lcwd.db.MultipleDb;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Entry point of the MultipleDb demo.
 * <p>
 * The application wires two independent JPA setups side by side:
 * an Oracle datasource (primary, see {@code OracleDbConfig}) for {@code User}
 * entities and a MySQL datasource (see {@code MySqlDbConfig}) for {@code Product}
 * entities. Each has its own DataSource, EntityManagerFactory and TransactionManager.
 */
@SpringBootApplication
public class MultipleDbApplication {

	public static void main(String[] args) {
		
		SpringApplication.run(MultipleDbApplication.class, args);
	
	
	}

}



