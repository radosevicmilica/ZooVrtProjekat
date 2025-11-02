package com.example.demo.prijava;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import model.Korisnik;
import model.Uloga;

@Service
public class KorisnikService {
	
	@Autowired
	private KorisnikRepository kr;
	
	@Autowired
	private UlogaRepository ur;
	
	public void registrujKorisnika(Korisnik korisnik) {
	    kr.save(korisnik);
	}
	
	public Korisnik prijaviKorisnika(String korisnickoIme, String lozinka) {
		Korisnik k = kr.findByKorisnickoIme(korisnickoIme);
		if(k != null && k.getLozinka().equals(lozinka)) {
			return k;
		}
		return null;
	}

	public boolean emailVecPostoji(String email) {
	    return kr.existsByEmail(email);
	}

	public Uloga nadjiUloguPoNazivu(String naziv) {
		 return ur.findByNaziv(naziv);
	}

}
