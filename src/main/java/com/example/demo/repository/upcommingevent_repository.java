package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.models.upcommingevent;
@Repository
public interface upcommingevent_repository extends JpaRepository<upcommingevent, Long> {

}
