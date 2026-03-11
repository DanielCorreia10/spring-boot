package com.example.spring_boot.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.spring_boot.model.Restaurant;

public interface RestaurantRepository extends JpaRepository<Restaurant, Long>{

}
