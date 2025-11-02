package com.example.demo.posetilac;

import java.util.Date;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import model.Korisnik;
import model.Ulaznica;

public interface UlaznicaRepository extends JpaRepository<Ulaznica, Integer> {
	
	List<Ulaznica> findByKorisnik(Korisnik korisnik);
	
	// Koristimo @Transactional i @Modifying da omogućimo izvršavanje JPQL UPDATE upita direktno iz repozitorijuma 
	//bez učitavanja entiteta u memoriju.

	@Transactional
    @Modifying
    @Query("update Ulaznica u set u.datumKupovine = :datumKupovine where u.id = :id")
    int updateUlaznicaById(@Param("id") Integer id, @Param("datumKupovine") Date datumKupovine);
}
