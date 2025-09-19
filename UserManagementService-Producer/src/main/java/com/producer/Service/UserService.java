package com.producer.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import com.producer.Entity.User;
import com.producer.Repository.UserRepository;

@Service
public class UserService {
    
	@Autowired
	private UserRepository repository;
	
	@Autowired
	private KafkaTemplate<String, String> kafkaTemplate;
	
	private static final String TOPIC = "user-events";
	
	public User addUser(User user) {
		User saved=repository.save(user);
		publishEvent("ADD",saved);
		return saved;
	}
	
	public User updateUser(User user) {
		User saved=repository.save(user);
		publishEvent("UPDATE",saved);
		return saved;
	}
	
	public void deleteUser(Long id) {
		User existing=repository.findById(id).orElseThrow();
		repository.findById(id);
		publishEvent("DELETE",existing);
	}
	
	private void publishEvent(String action,User user) {
		String message="{\"action\"" + action + "\",\"email\":\"" + user.getEmail() + "\",\"name\":\"" +user.getName() + "\" }";
		kafkaTemplate.send(TOPIC,message);
	}
	
}
