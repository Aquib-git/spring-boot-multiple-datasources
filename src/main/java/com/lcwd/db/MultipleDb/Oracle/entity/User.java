package com.lcwd.db.MultipleDb.Oracle.entity;

import com.lcwd.db.MultipleDb.Mysql.entity.Product;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * User entity stored in the Oracle {@code users} table.
 */
@Entity
@Table(name="users")



@AllArgsConstructor

@NoArgsConstructor

@Getter

@Setter

@Builder

public class User {
	
	@Id
	@GeneratedValue(strategy=GenerationType.AUTO)

	private int Id;
	
	private String FirstName;
	
	private String LastName;
	
	private String email;
}
