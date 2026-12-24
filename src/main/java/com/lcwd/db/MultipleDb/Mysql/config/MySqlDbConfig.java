package com.lcwd.db.MultipleDb.Mysql.config;

import java.util.HashMap;
import java.util.Map;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.core.env.Environment;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.jdbc.datasource.DriverManagerDataSource;
import org.springframework.orm.jpa.JpaTransactionManager;
import org.springframework.orm.jpa.JpaVendorAdapter;
import org.springframework.orm.jpa.LocalContainerEntityManagerFactoryBean;
import org.springframework.orm.jpa.vendor.HibernateJpaVendorAdapter;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.annotation.EnableTransactionManagement;

/**
 * JPA configuration for the secondary (MySQL) database.
 * <p>
 * Repositories in {@code Mysql.repo} are bound to the {@code secondEntityMangerFactoryBean}
 * and {@code secondtransactionManager} beans defined here, so they read/write MySQL
 * while the Oracle repositories keep using the primary beans.
 * Connection settings come from the {@code spring.datasource.*} properties.
 */
@Configuration

@EnableTransactionManagement

@EnableJpaRepositories(
		
		entityManagerFactoryRef="secondEntityMangerFactoryBean",
		
		basePackages={"com.lcwd.db.MultipleDb.Mysql.repo"},
		
		transactionManagerRef="secondtransactionManager"
		
		
		)

public class MySqlDbConfig {
	
	
	
	@Autowired
	private Environment environment;
	
	
	
	// MySQL DataSource built manually from spring.datasource.* (placeholders such as ${DB_PASSWORD} are resolved by Environment)
	
	@Bean(name="secondDataSource")
	
	public DataSource dataSource() {
		
		
		DriverManagerDataSource dataSource= new DriverManagerDataSource(); 
		
		dataSource.setUrl(environment.getProperty("spring.datasource.url"));
		
		dataSource.setDriverClassName(environment.getProperty("spring.datasource.driver-class-name"));
		
		dataSource.setUsername(environment.getProperty("spring.datasource.username"));
		
		dataSource.setPassword(environment.getProperty("spring.datasource.password"));
		
		return dataSource;
		
	}
	
	
	
	
	
	
	// EntityManagerFactory that scans only the MySQL entity package; schema is auto-updated (hbm2ddl=update)
	@Bean(name="secondEntityMangerFactoryBean")
	public LocalContainerEntityManagerFactoryBean EntityMangerFactoryBean() {
	
	 LocalContainerEntityManagerFactoryBean bean = new LocalContainerEntityManagerFactoryBean ();
	
	
	 bean.setDataSource(dataSource());
	 
	 JpaVendorAdapter adapter =new HibernateJpaVendorAdapter();
	 
	 bean.setJpaVendorAdapter(adapter);
	 
	 
	 Map<String, String> props =new HashMap<>();
	 
	 props.put("hibernate.show_sql", "true");
	 
	 props.put("hibernate.dialect", "org.hibernate.dialect.MySQLDialect");
	 
	 props.put("hibernate.hbm2ddl.auto", "update");
	 
	 bean.setJpaPropertyMap(props);
	 
	 bean.setPackagesToScan("com.lcwd.db.MultipleDb.Mysql.entity");
	 
	 
	 
	 
	 
	 
	 
	 return bean;
	 
	}
	
	
	
	// Transaction manager tied to the MySQL EntityManagerFactory
	
	
	@Bean(name="secondtransactionManager")
	public PlatformTransactionManager transactionManager() {
		
		JpaTransactionManager manager =new JpaTransactionManager();
		
		
		manager.setEntityManagerFactory(EntityMangerFactoryBean().getObject());
		
		
		return manager;
		
		
	}

}
