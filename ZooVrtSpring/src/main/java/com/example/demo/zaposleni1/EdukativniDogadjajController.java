package com.example.demo.zaposleni1;

import java.io.OutputStream;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.propertyeditors.CustomDateEditor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.WebDataBinder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.InitBinder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import model.Edukativnidogadjaj;
import model.Korisnik;
import net.sf.jasperreports.engine.JasperExportManager;
import net.sf.jasperreports.engine.JasperPrint;

@Controller
@RequestMapping("/zaposleniDogadjaj/")
public class EdukativniDogadjajController {

	@Autowired
	private EdukativniDogadjajService service;
	
	@GetMapping("nazadNaPocetnu")
	public String nazadNaPocetnu() {
		return "zaposleni/pocetna";
	}
	
	@GetMapping("sviDogadjaji")
    public String prikaziSveDogadjaje(Model model) {
        List<Edukativnidogadjaj> dogadjaji = service.sviDogadjaji();
        model.addAttribute("dogadjaji", dogadjaji);
        return "zaposleni/sviDogadjaji";
    }
	
	@GetMapping("mojiDogadjaji")
	public String prikaziMojeDogadjaje(HttpSession session, Model model) {
	    Korisnik prijavljeniKorisnik = (Korisnik) session.getAttribute("prijavljeniKorisnik");

	    if (prijavljeniKorisnik == null) {
	        return "prijava/login"; 
	    }

	    if (prijavljeniKorisnik.getUloga().getNaziv().equals("Zaposleni")) {
	        List<Edukativnidogadjaj> mojiDogadjaji = service.samoNjegoviDogadjaji(prijavljeniKorisnik.getId());
	        model.addAttribute("mojiDogadjaji", mojiDogadjaji);
	    }

	    return "zaposleni/mojiDogadjaji";
	}
	
	@InitBinder
	public void initBinder(WebDataBinder binder) {
	    SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd"); // format koji očekuješ
	    sdf.setLenient(false); // striktna provera datuma (npr. ne dozvoljava 32. januar)
	    binder.registerCustomEditor(Date.class, new CustomDateEditor(sdf, true));
	}

	
	@GetMapping("izmeniDogadjaj")
	public String prikaziFormuZaIzmenu(@RequestParam int id, Model model) {
	    Edukativnidogadjaj dogadjaj = service.nadjiPoId(id);
	    model.addAttribute("dogadjaj", dogadjaj);
	    return "zaposleni/izmeniDogadjaj";
	}
	
	@PostMapping("sacuvajIzmene")
	public String sacuvajIzmene(@RequestParam int id, 
	                             @RequestParam String naziv, 
	                             @RequestParam String opis, 
	                             @RequestParam Date datumOdrzavanja, 
	                             @RequestParam int kapacitet, 
	                             @RequestParam int korisnikId) {
	    Edukativnidogadjaj dogadjaj = service.nadjiPoId(id);
	    Korisnik zaposleni = service.findById(korisnikId);
	    
	    dogadjaj.setNaziv(naziv);
	    dogadjaj.setOpis(opis);
	    dogadjaj.setDatumOdrzavanja(datumOdrzavanja);
	    dogadjaj.setKapacitet(kapacitet);
	    dogadjaj.setKorisnik(zaposleni);
	    
	    service.sacuvaj(dogadjaj);
	    return "redirect:/zaposleniDogadjaj/mojiDogadjaji";
	}

	@GetMapping("obrisiDogadjaj")
	public String obrisiDogadjaj(@RequestParam int id) {
	    service.obrisi(id);
	    return "zaposleni/pocetna";
	}

	@GetMapping("dodajDogadjaj")
	public String dodajDogadjaj(HttpSession session) {
	    Korisnik prijavljeniKorisnik = (Korisnik) session.getAttribute("prijavljeniKorisnik");

	    if (prijavljeniKorisnik == null) {
	        return "prijava/login";
	    }

	    return "zaposleni/dodajDogadjaj";
	}

	@PostMapping("sacuvajDogadjaj")
	public String sacuvajNoviDogadjaj(@RequestParam String naziv, @RequestParam String opis, @RequestParam Date datumOdrzavanja, @RequestParam int kapacitet, 
			HttpSession session) {
	    
	    Korisnik prijavljeniKorisnik = (Korisnik) session.getAttribute("prijavljeniKorisnik");
	    
	    Edukativnidogadjaj dogadjaj = new Edukativnidogadjaj();
	    dogadjaj.setNaziv(naziv);
	    dogadjaj.setOpis(opis);
	    dogadjaj.setDatumOdrzavanja(datumOdrzavanja);
	    dogadjaj.setKapacitet(kapacitet);
	    dogadjaj.setKorisnik(prijavljeniKorisnik);

	    service.sacuvaj(dogadjaj);

	    return "redirect:/zaposleniDogadjaj/mojiDogadjaji";
	}

	@GetMapping("preuzmiIzvestaj")
	public String getIzvestaj(@RequestParam("id")Integer id, HttpServletResponse response, Model m) {
		try {
			JasperPrint jasperReport = service.kreirajIzvestaj(id);
			response.setContentType("application/x-download");
			response.addHeader("Content-disposition", "attachment; filename=posetiociDogadjaja.pdf");
			OutputStream out = response.getOutputStream();
			JasperExportManager.exportReportToPdfStream(jasperReport, out);
			out.close();
		} catch(Exception e) {
			e.printStackTrace();
		}
		return "zaposleni/sviDogadjaji";
	}

	@GetMapping("statistikaDogadjaja")
    public String prikaziStatistikuDogadjajaPoZaposlenom(Model model) {
        List<Object[]> statistika = service.brojDogadjajaPoZaposlenom();
        model.addAttribute("statistika", statistika);
        return "zaposleni/statistikaDogadjaja";
    }

	@GetMapping("statistikaPoMesecu")
	public String prikaziStatistikuPoMesecu(Model model) {
	    List<Object[]> statistika = service.brojDogadjajaPoMesecu();
	    model.addAttribute("statistika", statistika);
	    return "zaposleni/statistikaPoMesecu";  
	}

}
