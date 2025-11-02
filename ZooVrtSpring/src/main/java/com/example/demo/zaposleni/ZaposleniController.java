package com.example.demo.zaposleni;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.demo.zaposleni.dtos.HranaDTO;
import com.example.demo.zaposleni.dtos.StanisteDTO;
import com.example.demo.zaposleni.dtos.ZivotinjeDTO;

import jakarta.validation.Valid;
import model.Hrana;
import model.Staniste;
import model.Zivotinja;

@Controller
@RequestMapping("/zaposleniKontroler/")
public class ZaposleniController {

	@Autowired
	private ZaposleniService service;

	@GetMapping("nazadNaPocetnu")
	public String nazadNaPocetnu() {
		return "zaposleni/pocetna";
	}

	@GetMapping("sveZivotinje")
	public String prikaziZivotinje(Model model) {
		List<Zivotinja> lista = service.sveZivotinje();
		if (!lista.isEmpty()) {
			model.addAttribute("zivotinje", lista);
		} else {
			model.addAttribute("greska", "Nema dostupnih životinja.");
		}
		return "zaposleni/zivotinje";
	}

	@GetMapping("izmeniZivotinju")
	public String prikaziFormuZaIzmenu(@RequestParam int id, Model model) {
		Zivotinja zivotinja = service.nadjiZivotinjuPoId(id);
		if (zivotinja != null) {
			model.addAttribute("zivotinja", zivotinja);
			return "zaposleni/izmeniZivotinju";
		} else {
			model.addAttribute("greska", "Životinja nije pronađena.");
			return "zaposleniKontroler/sveZivotinje";
		}
	}

	@PostMapping("sacuvajIzmene")
	public String sacuvajIzmene(@RequestParam int id, @RequestParam String ime, @RequestParam int starost,
			@RequestParam String vrsta) {
		Zivotinja zivotinja = service.nadjiZivotinjuPoId(id);
		if (zivotinja != null) {
			zivotinja.setIme(ime);
			zivotinja.setStarost(starost);
			zivotinja.setVrsta(vrsta);
			service.sacuvajZivotinju(zivotinja);
		}
		return "redirect:/zaposleniKontroler/sveZivotinje";
	}

	@GetMapping("pretragaZivotinja")
	public String prikaziPretragu(Model model) {
		model.addAttribute("stanista", service.svaStanista());
		model.addAttribute("hrane", service.svaHrana());
		return "zaposleni/pretragaZivotinja";
	}

	@PostMapping("pretragaZivotinja")
	public String pretraziZivotinje(@RequestParam(name = "stanisteId", required = false) Integer stanisteId,
			@RequestParam(name = "hranaId", required = false) Integer hranaId, Model model) {
		List<Zivotinja> rezultat = service.pretraziZivotinje(stanisteId, hranaId);
		model.addAttribute("rezultat", rezultat);
		model.addAttribute("stanista", service.svaStanista());
		model.addAttribute("hrane", service.svaHrana());
		return "zaposleni/pretragaZivotinja";
	}

	@GetMapping("obrisiZivotinju")
	public String obrisiZivotinju(@RequestParam("id") int id, Model model) {
		service.obrisiZivotinju(id);

		model.addAttribute("stanista", service.svaStanista());
		model.addAttribute("hrane", service.svaHrana());
		model.addAttribute("rezultat", service.sveZivotinje());
		model.addAttribute("poruka", "Uspešno obrisana životinja!");

		return "zaposleni/pretragaZivotinja";
	}

	@GetMapping("dodajZivotinju")
	public String prikaziFormuZaDodavanje(Model model) {
		model.addAttribute("stanista", service.svaStanista());
		model.addAttribute("hrane", service.svaHrana());
		model.addAttribute("zivotinjaDTO", new ZivotinjeDTO()); 
		return "zaposleni/dodajZivotinju";
	}
	
	@PostMapping("dodajZivotinju")
	public String sacuvajNovuZivotinju(@ModelAttribute @Valid ZivotinjeDTO zivotinjaDTO, BindingResult result, Model model) {

	    if (result.hasErrors()) {
	        model.addAttribute("stanista", service.svaStanista());
	        model.addAttribute("hrane", service.svaHrana());
	        model.addAttribute("greske", result.getAllErrors());
	        return "zaposleni/dodajZivotinju";
	    }

	    Staniste staniste = service.nadjiStanistePoId(zivotinjaDTO.getStanisteId());
	    Hrana hrana = service.nadjiHranaPoId(zivotinjaDTO.getHranaId());

	    if (staniste == null || hrana == null) {
	        model.addAttribute("greska", "Greška pri unosu staništa ili hrane.");
	        return "zaposleni/dodajZivotinju";
	    }

	    Zivotinja zivotinja = new Zivotinja();
	    zivotinja.setIme(zivotinjaDTO.getIme());
	    zivotinja.setStarost(zivotinjaDTO.getStarost());
	    zivotinja.setVrsta(zivotinjaDTO.getVrsta());
	    zivotinja.setStaniste(staniste);
	    zivotinja.setHrana(hrana);

	    service.sacuvajZivotinju(zivotinja);

	    return "redirect:/zaposleniKontroler/sveZivotinje";
	}

	
	@GetMapping("dodajStaniste")
	public String dodajStaniste(Model model) {
		model.addAttribute("stanisteDTO", new StanisteDTO());
		return "zaposleni/dodajStaniste";
	}
	
	@PostMapping("dodajStaniste")
	public String dodajStaniste(@Valid @ModelAttribute StanisteDTO stanisteDTO, BindingResult bindingResult, Model model) {
	    if (bindingResult.hasErrors()) {
	        model.addAttribute("greske", bindingResult.getAllErrors());
	        return "zaposleni/dodajStaniste";
	    }

	    service.dodajStaniste(stanisteDTO);

	    model.addAttribute("poruka", "Stanište uspešno dodato!");
	    return "zaposleni/dodajStaniste";
	}
	
	@GetMapping("dodajHranu")
	public String dodajHranu(Model model) {
	    model.addAttribute("hranaDTO", new HranaDTO());
	    return "zaposleni/dodajHranu";
	}

	@PostMapping("dodajHranu")
	public String dodajHranu(@Valid @ModelAttribute HranaDTO hranaDTO, BindingResult bindingResult, Model model) {
	    if (bindingResult.hasErrors()) {
	        model.addAttribute("greske", bindingResult.getAllErrors());
	        return "zaposleni/dodajHranu";
	    }

	    service.dodajHranu(hranaDTO);

	    model.addAttribute("poruka", "Hrana uspešno dodata!");
	    return "zaposleni/dodajHranu";
	}

}
