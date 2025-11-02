package com.example.demo.zaposleni1;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import model.Prijavanadogadjaj;

public interface PrijavaNaDogadjajRepository extends JpaRepository<Prijavanadogadjaj, Integer> {
	
	List<Prijavanadogadjaj> findByEdukativnidogadjajId(int edukativniDogadjajId);
	
	

}
