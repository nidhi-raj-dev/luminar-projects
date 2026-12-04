package com.flower.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.flower.entity.Flower;

public interface FlowerRepo extends JpaRepository<Flower,Integer> {

}
