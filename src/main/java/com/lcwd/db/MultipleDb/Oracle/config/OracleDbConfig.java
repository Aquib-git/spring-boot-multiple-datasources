package com.lcwd.db.MultipleDb.Oracle.config;

import java.util.*;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.core.env.Environment;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.jdbc.datasource.DriverManagerDataSource;
import org.springframework.orm.jpa.LocalContainerEntityManagerFactoryBean;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.annotation.EnableTransactionManagement;
import org.springframework.orm.jpa.vendor.HibernateJpaVendorAdapter;

import org.springframework.orm.jpa.JpaVendorAdapter;

import org.springframework.orm.jpa.*;


/**
 * JPA configuration for the primary (Oracle) database.
 * <p>
 * All beans here are marked {@link Primary}, so any injection point that does not
 * ask for a specific bean name (including Spring Boot internals) gets Oracle.
 * Repositories in {@code Oracle.repo} are bound to these beans. Connection settings
 * come from the custom {@code primary.datasource.*} properties.
 */
@Configuration

@EnableTransactionManagement

@EnableJpaRepositories(
		
		entityManagerFactoryRef="EntityMangerFactoryBean",
		
		basePackages={"com.lcwd.db.MultipleDb.Oracle.repo"},
		
		transactionManagerRef="transactionManager"
		
		
		)

public class OracleDbConfig {
	
	
	@Autowired
	private Environment environment;
	
	
	
	// Primary Oracle DataSource built from primary.datasource.*
	@Bean
	
	@Primary
	public DataSource dataSource() {
		
		
		DriverManagerDataSource dataSource= new DriverManagerDataSource(); 
		
		dataSource.setUrl(environment.getProperty("primary.datasource.url"));
		
		dataSource.setDriverClassName(environment.getProperty("primary.datasource.driver-class-name"));
		
		dataSource.setUsername(environment.getProperty("primary.datasource.username"));
		
		dataSource.setPassword(environment.getProperty("primary.datasource.password"));
		
		return dataSource;
		
	}
	
	
	
	
	
	
	// EntityManagerFactory that scans only the Oracle entity package; schema is auto-updated (hbm2ddl=update)
	@Primary
	@Bean(name="EntityMangerFactoryBean")
	public LocalContainerEntityManagerFactoryBean EntityMangerFactoryBean() {
	
	 LocalContainerEntityManagerFactoryBean bean = new LocalContainerEntityManagerFactoryBean ();
	
	
	 bean.setDataSource(dataSource());
	 
	 JpaVendorAdapter adapter =new HibernateJpaVendorAdapter();
	 
	 bean.setJpaVendorAdapter(adapter);
	 
	 
	 Map<String, String> props =new HashMap<>();
	 
	 props.put("hibernate.show_sql", "true");
	 
	 props.put("hibernate.dialect", "org.hibernate.dialect.OracleDialect");
	 
	 props.put("hibernate.hbm2ddl.auto", "update");
	 
	 bean.setJpaPropertyMap(props);
	 
	 bean.setPackagesToScan("com.lcwd.db.MultipleDb.Oracle.entity");
	 
	 
	 
	 
	 
	 
	 
	 return bean;
	 
	}
	
	
	
	// Default transaction manager (used by @Transactional when no manager is named)
	
	@Primary
	@Bean(name="transactionManager")
	public PlatformTransactionManager transactionManager() {
		
		JpaTransactionManager manager =new JpaTransactionManager();
		
		
		manager.setEntityManagerFactory(EntityMangerFactoryBean().getObject());
		
		
		return manager;
		
		
	}

}
