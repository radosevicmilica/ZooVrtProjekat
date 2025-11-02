package com.example.demo.zaposleni1;


import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import model.Edukativnidogadjaj;

public interface EdukativniDogadjajRepository extends JpaRepository<Edukativnidogadjaj, Integer> {

	List<Edukativnidogadjaj> findByKorisnikId(int korisnikId);

	// uzimaju se samo događaji koji imaju dodeljenog korisnika (organizatora)
	// grupiše po korisničkom imenu zaposlenog
	@Query("select e.korisnik.korisnickoIme, count(e) from Edukativnidogadjaj e where e.korisnik is not null group by e.korisnik.korisnickoIme order by count(e) desc")
		List<Object[]> brojDogadjajaPoZaposlenom();

		//Funkcija function('month', ...) poziva SQL funkciju MONTH()
	@Query("select function('month', e.datumOdrzavanja) as mesec, count(e) as broj FROM Edukativnidogadjaj e group by "
			+ "function('month', e.datumOdrzavanja) order by mesec")
		List<Object[]> brojDogadjajaPoMesecu();



}
