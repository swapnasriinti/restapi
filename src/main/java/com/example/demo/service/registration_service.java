package com.example.demo.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


import com.example.demo.models.registration;
import com.example.demo.repository.registration_repository;

import jakarta.transaction.Transactional;

@Service
public class registration_service {
	@Autowired
	registration_repository repo;

	public String adduser(registration r) {
		repo.save(r);
		return "successfully added";
	}

	public List<registration> getall() {
		return repo.findAll();

	}

	public Optional<registration> getbyemail(String email) {
		return repo.findByEmail(email);
	}

	@Transactional
	public String deleteuser(String email) {
		repo.deleteByEmail(email);
		return "successfully deleted : "+email;
	}

}
