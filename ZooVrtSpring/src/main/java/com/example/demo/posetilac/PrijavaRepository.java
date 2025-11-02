package com.example.demo.posetilac;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import model.Edukativnidogadjaj;
import model.Korisnik;
import model.Prijavanadogadjaj;

public interface PrijavaRepository extends JpaRepository<Prijavanadogadjaj, Integer> {

	boolean existsByKorisnikAndEdukativnidogadjaj(Korisnik korisnik, Edukativnidogadjaj dogadjaj);
    int countByEdukativnidogadjaj(Edukativnidogadjaj dogadjaj);
    
    public List<Prijavanadogadjaj> findByKorisnik(Korisnik korisnik);
    
	public Prijavanadogadjaj findByKorisnikAndEdukativnidogadjaj(Korisnik korisnik, Edukativnidogadjaj dogadjaj);

}
