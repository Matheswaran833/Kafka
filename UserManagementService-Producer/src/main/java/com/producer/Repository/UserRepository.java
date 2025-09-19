package com.producer.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.producer.Entity.User;

public interface UserRepository extends JpaRepository<User,Long>{

}
