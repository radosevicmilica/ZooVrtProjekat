package com.example.demo.zaposleni;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import model.Zivotinja;

public interface ZivotinjaRepository extends JpaRepository<Zivotinja, Integer> {

	@Query("select z from Zivotinja z where z.staniste.id = :stanisteId and z.hrana.id = :hranaId")
	List<Zivotinja> pretraziZivotinje(@Param("stanisteId") int stanisteId, @Param("hranaId") int hranaId);
	
	List<Zivotinja> findByStanisteIdOrderByStarostAsc(Integer stanisteId);

	List<Zivotinja> findByHranaIdOrderByStarostAsc(Integer hranaId);



}
