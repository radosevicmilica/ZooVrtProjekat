package com.example.demo.zaposleni;

import org.springframework.data.jpa.repository.JpaRepository;

import model.Hrana;

public interface HranaRepository extends JpaRepository<Hrana, Integer> {

}
