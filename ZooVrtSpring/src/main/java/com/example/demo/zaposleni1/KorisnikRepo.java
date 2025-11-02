package com.example.demo.zaposleni1;

import org.springframework.data.jpa.repository.JpaRepository;

import model.Korisnik;

public interface KorisnikRepo extends JpaRepository<Korisnik, Integer> {

}
