package com.example.demo.prijava;

import java.util.Date;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.example.demo.prijava.dtos.KorisnikDTO;
import com.example.demo.security.CustomUserDetail;
import com.example.demo.security.EmailService;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import model.Korisnik;
import model.Uloga;

@Controller
@RequestMapping("/korisnik/")
public class KorisnikController {

	@Autowired
	private KorisnikService service;

	@Autowired
	private EmailService emailService;
	
	@Autowired
	private PasswordEncoder passwordEncoder;

//	@GetMapping("/")
//	public String prikaziIndex() {
//		return "index.html";
//	}

	@GetMapping("registracija")
	public String prikaziRegistraciju(Model model) {
		model.addAttribute("korisnikDTO", new KorisnikDTO());
		return "prijava/registracija";
	}

	@PostMapping("registracija")
	public String registrujKorisnika(@ModelAttribute("korisnikDTO") @Valid KorisnikDTO dto, BindingResult result,
			Model model) {

		if (result.hasErrors()) {
			model.addAttribute("greske", result.getAllErrors());
			return "prijava/registracija";
		}

		if (service.emailVecPostoji(dto.getEmail())) {
			model.addAttribute("greska", "emailPostoji");
			return "prijava/registracija";
		}

		Uloga korisnikUloga = service.nadjiUloguPoNazivu(dto.getUloga());
		if (korisnikUloga == null) {
			model.addAttribute("greska", "Neispravna uloga");
			return "prijava/registracija";
		}

		Korisnik korisnik = new Korisnik();
		korisnik.setKorisnickoIme(dto.getKorisnickoIme());
		korisnik.setEmail(dto.getEmail());
		korisnik.setLozinka(passwordEncoder.encode(dto.getLozinka()));
		korisnik.setDatumRegistracije(new Date());
		korisnik.setUloga(korisnikUloga);

		service.registrujKorisnika(korisnik);

		emailService.posaljiDobrodoslicu(korisnik);

		return "prijava/login";
	}

	@GetMapping("prijava")
	public String prikaziPrijavu() {
		return "prijava/login";
	}

	@GetMapping("getPocetnaUlogovan")
	public String getPocetnaUlogovan(HttpServletRequest request) {
		Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
		Korisnik k = ((CustomUserDetail) authentication.getPrincipal()).getKorisnik(); //vraca detalje o korisniku 
		request.getSession().setAttribute("prijavljeniKorisnik", k);

		if (k.getUloga().getNaziv().equals("Zaposleni")) {
			return "zaposleni/pocetna";
		} else if (k.getUloga().getNaziv().equals("Posetilac")) {
			return "posetilac/pocetna";
		} else {
			return "prijava/login";
		}
	}
}
//	@PostMapping("prijava")
//	public String prijaviKorisnika(@RequestParam String korisnickoIme, @RequestParam String lozinka, Model model, HttpSession session) {
//		Korisnik korisnik = service.prijaviKorisnika(korisnickoIme, lozinka);
//		if (korisnik != null) {
//			model.addAttribute("korisnik", korisnik);
//			session.setAttribute("prijavljeniKorisnik", korisnik);
//			
//			if (korisnik.getUloga().getNaziv().equals("Zaposleni")) {
//				return "zaposleni/pocetna";
//			} else if (korisnik.getUloga().getNaziv().equals("Posetilac")) {
//				return "posetilac/pocetna";
//			} else {
//                model.addAttribute("greska", "Neispravna uloga korisnika");
//                return "prijava/login";
//            }
//        } else {
//            model.addAttribute("greska", "Neispravni podaci za prijavu");
//            return "prijava/login";
//        }
//	}

