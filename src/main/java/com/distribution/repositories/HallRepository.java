package com.distribution.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.distribution.entities.Hall;

public interface HallRepository extends JpaRepository<Hall, Integer> {

}
