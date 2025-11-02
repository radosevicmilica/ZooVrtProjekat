package com.example.demo.posetilac;

import java.io.OutputStream;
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

import com.example.demo.posetilac.dtos.UlaznicaDTO;
import com.example.demo.security.EmailService;

import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import model.Edukativnidogadjaj;
import model.Korisnik;
import model.Ulaznica;
import model.Zivotinja;
import net.sf.jasperreports.engine.JasperExportManager;
import net.sf.jasperreports.engine.JasperPrint;

@Controller
@RequestMapping("/posetilacKontroler/")
public class PosetilacController {

	@Autowired
	private PosetilacService service;
	
	@Autowired
	private EmailService emailService;
	
	@GetMapping("nazadNaPocetnu")
	public String nazadNaPocetnu() {
		return "posetilac/pocetna";
	}
	
	@GetMapping("kupiUlaznicu")
	public String prikaziFormu(Model model) {
	    model.addAttribute("ulaznicaDTO", new UlaznicaDTO());
	    model.addAttribute("tipoviUlaznica", new String[]{"dečija", "odrasla", "grupna"});
	    return "posetilac/kupovinaUlaznice";
	}

	@PostMapping("kupiUlaznicu")
	public String kupiUlaznicu(@Valid @ModelAttribute("ulaznicaDTO") UlaznicaDTO ulaznicaDTO, BindingResult bindingResult, HttpSession session,
	                           Model model) {
	    model.addAttribute("tipoviUlaznica", new String[]{"dečija", "odrasla", "grupna"});

	    if (bindingResult.hasErrors()) {
	        model.addAttribute("greske", bindingResult.getAllErrors());
	        return "posetilac/kupovinaUlaznice";
	    }

	    Korisnik korisnik = (Korisnik) session.getAttribute("prijavljeniKorisnik");

	    UlaznicaDTO rezultat = service.kupiUlaznicu(korisnik, ulaznicaDTO.getTip(), ulaznicaDTO.getDatumKupovine());

	    model.addAttribute("ulaznicaDTO", rezultat);
	    model.addAttribute("poruka", "Ulaznica uspešno kupljena!");

	    return "posetilac/kupovinaUlaznice";
	}

    @GetMapping("prikazi")
    public String prikaziDogadjaje(Model model) {
        List<Edukativnidogadjaj> dogadjaji = service.sviDogadjaji();
        model.addAttribute("dogadjaji", dogadjaji);
        return "posetilac/dogadjaji";
    }
    
    @PostMapping("prijava")
    public String prijaviNaDogadjaj(@RequestParam("dogadjajId") int dogadjajId, HttpSession session, Model model) {
        Korisnik korisnik = (Korisnik) session.getAttribute("prijavljeniKorisnik");
        
        String rezultat = service.prijaviKorisnikaNaDogadjaj(korisnik, dogadjajId);
        model.addAttribute("rezultat", rezultat);

        //za mejl uspesna prijava
        Edukativnidogadjaj dogadjaj = service.nadjiDogadjajPoId(dogadjajId);
        if (dogadjaj != null) {
            emailService.posaljiPotvrduPrijave(
                korisnik,
                dogadjaj.getNaziv(),
                dogadjaj.getDatumOdrzavanja().toString()
            );
        }
        
        List<Edukativnidogadjaj> dogadjaji = service.sviDogadjaji();
        model.addAttribute("dogadjaji", dogadjaji);
        return "posetilac/dogadjaji"; 
    }
    
    @GetMapping("prikaziPrijavljeneDogadjaje")
    public String prikaziPrijavljeneDogadjaje(HttpSession session, Model model) {
        Korisnik korisnik = (Korisnik) session.getAttribute("prijavljeniKorisnik");
        
        List<Edukativnidogadjaj> prijavljeniDogadjaji = service.sviPrijavljeniDogadjaji(korisnik);
        
        model.addAttribute("prijavljeniDogadjaji", prijavljeniDogadjaji);
        
        return "posetilac/prijavljeniDogadjaji";
    }

    @PostMapping("odjava")
    public String odjaviSaDogadjaja(@RequestParam("dogadjajId") int dogadjajId, HttpSession session, Model model) {
        Korisnik korisnik = (Korisnik) session.getAttribute("prijavljeniKorisnik");
        String rezultat = service.odjaviKorisnikaSaDogadjaja(korisnik, dogadjajId);
        model.addAttribute("rezultat", rezultat);

        List<Edukativnidogadjaj> prijavljeniDogadjaji = service.sviPrijavljeniDogadjaji(korisnik);
        model.addAttribute("prijavljeniDogadjaji", prijavljeniDogadjaji);

        return "posetilac/prijavljeniDogadjaji";
    }

    
    @GetMapping("prikaziKupljeneUlaznice")
    public String prikaziKupljeneUlaznice(HttpSession session, Model model) {
        Korisnik korisnik = (Korisnik) session.getAttribute("prijavljeniKorisnik");
        
        List<Ulaznica> ulaznice = service.sveKupljeneUlaznice(korisnik);
        model.addAttribute("ulaznice", ulaznice);
        
        return "posetilac/kupljeneUlaznice";
    }
    
    @GetMapping("stampajUlaznicu")
    public String kreirajUlaznicu(@RequestParam("id") Integer id, HttpServletResponse response, Model m) {
    	try {
			JasperPrint jasperReport = service.kreirajUlaznicu(id);
			response.setContentType("application/x-download");
			response.addHeader("Content-disposition", "attachment; filename=Ulaznica.pdf");
			OutputStream out = response.getOutputStream();
			JasperExportManager.exportReportToPdfStream(jasperReport, out);
			out.close();
		} catch(Exception e) {
			e.printStackTrace();
		}
		return "posetilac/kupljeneUlaznice";
    }
    
    @GetMapping("izborIzvestaja")
    public String prikaziIzborIzvestaja(Model model) {
        return "posetilac/izborIzvestaja";
    }

    @GetMapping("filtrirajPoStanistuForma")
    public String prikaziFormuZaStaniste(Model model) {
        model.addAttribute("stanista", service.svaStanista());
        return "posetilac/izborPoStanistu";
    }

    @GetMapping("filtrirajPoHraniForma")
    public String prikaziFormuZaHranu(Model model) {
        model.addAttribute("hrane", service.svaHrana());
        return "posetilac/izborPoHrani";
    }

    @GetMapping("prikaziZivotinjePoStanistu")
    public String prikaziIzvestajPoStanistu(@RequestParam("stanisteId") Integer stanisteId, HttpServletResponse response, Model model) {
        try {
        	List<Zivotinja> zivotinje = service.nadjiPoStanistu(stanisteId);

            if (zivotinje.isEmpty()) {
                model.addAttribute("poruka", "Nema životinja za izabrano stanište.");
                model.addAttribute("stanista", service.svaStanista());
                return "posetilac/izborPoStanistu";
            }
        	
            JasperPrint jasperPrint = service.kreirajIzvestajPoStanistu(stanisteId);
            response.setContentType("application/pdf");
            response.addHeader("Content-Disposition", "inline; filename=Zivotinje.pdf");
            OutputStream out = response.getOutputStream();
            JasperExportManager.exportReportToPdfStream(jasperPrint, out);
            out.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }
    
    @GetMapping("prikaziZivotinjePoHrani")
    public String prikaziIzvestajPoHrani(@RequestParam("hranaId") Integer hranaId, HttpServletResponse response, Model model) {
        try {
        	List<Zivotinja> zivotinje = service.nadjiPoStanistu(hranaId);

            if (zivotinje.isEmpty()) {
                model.addAttribute("poruka", "Nema životinja za izabranu hranu.");
                model.addAttribute("hrane", service.svaHrana());
                return "posetilac/izborPoHrani";
            }
        	
            JasperPrint jasperPrint = service.kreirajIzvestajPoHrani(hranaId);
            response.setContentType("application/pdf");
            response.addHeader("Content-Disposition", "inline; filename=Zivotinje.pdf");
            OutputStream out = response.getOutputStream();
            JasperExportManager.exportReportToPdfStream(jasperPrint, out);
            out.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }



}
