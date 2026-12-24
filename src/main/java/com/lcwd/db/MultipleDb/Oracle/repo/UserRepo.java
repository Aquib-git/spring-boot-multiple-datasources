package com.lcwd.db.MultipleDb.Oracle.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.lcwd.db.MultipleDb.Mysql.entity.Product;
import com.lcwd.db.MultipleDb.Oracle.entity.User;

/**
 * Spring Data repository for {@link User}; backed by the primary Oracle datasource.
 */
public interface UserRepo extends  JpaRepository<User,Integer> {
	
	//Product findByTitle(String title); 

}
