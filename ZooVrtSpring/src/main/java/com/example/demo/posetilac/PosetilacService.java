package com.example.demo.posetilac;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.posetilac.dtos.UlaznicaDTO;
import com.example.demo.zaposleni.HranaRepository;
import com.example.demo.zaposleni.StanisteRepository;
import com.example.demo.zaposleni.ZivotinjaRepository;

import model.Edukativnidogadjaj;
import model.Hrana;
import model.Korisnik;
import model.Prijavanadogadjaj;
import model.Staniste;
import model.Ulaznica;
import model.Zivotinja;
import net.sf.jasperreports.engine.JRException;
import net.sf.jasperreports.engine.JasperCompileManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;

@Service
public class PosetilacService {

	@Autowired
	private UlaznicaRepository ur;
	
	@Autowired
	private PrijavaRepository pr;
	
	@Autowired
	private EdukativniDogadjajRepo er;
	
	@Autowired
	private StanisteRepository sr;
	
	@Autowired
	private HranaRepository hr;
	
	@Autowired
	private ZivotinjaRepository zr;
	
	public UlaznicaDTO kupiUlaznicu(Korisnik posetilac, String tip, Date datum) {
	    double cena = switch (tip) {
	        case "dečija" -> 300;
	        case "odrasla" -> 500;
	        case "grupna" -> 400;
	        default -> 0;
	    };

	    Ulaznica ulaznica = new Ulaznica();
	    ulaznica.setKorisnik(posetilac);
	    ulaznica.setTip(tip);
	    ulaznica.setCena(cena);
	    ulaznica.setDatumKupovine(datum);
	    
	    ulaznica = ur.save(ulaznica);

	    UlaznicaDTO dto = new UlaznicaDTO();
	    dto.setTip(tip);
	    dto.setDatumKupovine(datum);
	    dto.setCena(cena);

	    return dto;
	}
	
	public List<Edukativnidogadjaj> sviDogadjaji(){
		return er.findAll();
	}
	
	public String prijaviKorisnikaNaDogadjaj(Korisnik korisnik, int dogadjajId) {
		Edukativnidogadjaj dogadjaj = er.findById(dogadjajId).get();
        
        if (dogadjaj == null) {
            return "Događaj ne postoji!";
        }
        
        if (pr.existsByKorisnikAndEdukativnidogadjaj(korisnik, dogadjaj)) {
            return "Već ste prijavljeni na ovaj događaj!";
        }

        if (pr.countByEdukativnidogadjaj(dogadjaj) >= dogadjaj.getKapacitet()) {
            return "Kapacitet događaja je popunjen!";
        }

        Prijavanadogadjaj prijava = new Prijavanadogadjaj();
        prijava.setKorisnik(korisnik);
        prijava.setEdukativnidogadjaj(dogadjaj);
        pr.save(prijava);

        return "Uspešno ste se prijavili na događaj! Proverite mejl radi provere, hvala.";
    }
	
	public List<Edukativnidogadjaj> sviPrijavljeniDogadjaji(Korisnik posetilac) {
	    List<Prijavanadogadjaj> prijave = pr.findByKorisnik(posetilac);
	    List<Edukativnidogadjaj> dogadjaji = new ArrayList<>();
	    for (Prijavanadogadjaj prijava : prijave) {
	        dogadjaji.add(prijava.getEdukativnidogadjaj());	
	    }
	    return dogadjaji;
	}
	
	public String odjaviKorisnikaSaDogadjaja(Korisnik korisnik, int dogadjajId) {
	    Edukativnidogadjaj dogadjaj = er.findById(dogadjajId).orElse(null);
	    if (dogadjaj == null) {
	        return "Događaj ne postoji!";
	    }

	    Prijavanadogadjaj prijava = pr.findByKorisnikAndEdukativnidogadjaj(korisnik, dogadjaj);
	   
	    pr.delete(prijava);
	    return "Uspešno ste se odjavili sa događaja!";
	}


	public List<Ulaznica> sveKupljeneUlaznice(Korisnik korisnik) {
	    return ur.findByKorisnik(korisnik);
	}

	public JasperPrint kreirajUlaznicu(Integer id) throws JRException, IOException {
		Ulaznica ulaznica = ur.findById(id).get();
		Map<String, Object> data = new HashMap<String, Object>();
		data.put("ImePosetioca", ulaznica.getKorisnik().getKorisnickoIme());
		data.put("TipUlaznice", ulaznica.getTip());
		data.put("Datum", ulaznica.getDatumKupovine());
		data.put("Cena",(int) ulaznica.getCena());
		List<Map<String, Object>> lista = new ArrayList<>();
		lista.add(data);
		JRBeanCollectionDataSource dataSource = new JRBeanCollectionDataSource(lista);
		InputStream inputStream = this.getClass().getResourceAsStream("/jasperreports/Ulaznica.jrxml");
		JasperReport jasperReport = JasperCompileManager.compileReport(inputStream);
		Map<String, Object> params = new HashMap<String, Object>();
		JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, params, dataSource);
		inputStream.close();
		return jasperPrint;
	}
	

	public List<Staniste> svaStanista() {
	    return sr.findAll();
	}
	
	public List<Hrana> svaHrana() {
	    return hr.findAll();
	}

	public List<Zivotinja> nadjiPoStanistu(Integer stanisteId) {
	    return zr.findByStanisteIdOrderByStarostAsc(stanisteId);
	}

	public JasperPrint kreirajIzvestajPoStanistu(Integer stanisteId) throws JRException, IOException {
	    List<Zivotinja> zivotinje = zr.findByStanisteIdOrderByStarostAsc(stanisteId);

	    List<Map<String, Object>> data = new ArrayList<>();
	    for (Zivotinja z : zivotinje) {
	        Map<String, Object> map = new HashMap<>();
	        map.put("Ime", z.getIme());
	        map.put("Starost", z.getStarost());
	        map.put("Vrsta", z.getVrsta());
	        map.put("Hrana", z.getHrana().getNaziv() + " (" + z.getHrana().getTip() + ")");
	        map.put("Staniste", z.getStaniste().getNaziv() + " (" + z.getStaniste().getTemperatura() + "°C)");
	        data.add(map);
	    }

	    JRBeanCollectionDataSource dataSource = new JRBeanCollectionDataSource(data);
	    InputStream inputStream = this.getClass().getResourceAsStream("/jasperreports/Enciklopedija.jrxml");
	    JasperReport jasperReport = JasperCompileManager.compileReport(inputStream);

	    Map<String, Object> params = new HashMap<>();
	    params.put("nazivStanista", zivotinje.get(0).getStaniste().getNaziv());

	    JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, params, dataSource);
	    inputStream.close();
	    return jasperPrint;
	}
	
	public List<Zivotinja> nadjiPoHrani(Integer hranaId) {
	    return zr.findByHranaIdOrderByStarostAsc(hranaId);
	}
	
	public JasperPrint kreirajIzvestajPoHrani(Integer hranaId) throws JRException, IOException {
	    List<Zivotinja> zivotinje = zr.findByHranaIdOrderByStarostAsc(hranaId);

	    List<Map<String, Object>> data = new ArrayList<>();
	    for (Zivotinja z : zivotinje) {
	        Map<String, Object> map = new HashMap<>();
	        map.put("Ime", z.getIme());
	        map.put("Starost", z.getStarost());
	        map.put("Vrsta", z.getVrsta());
	        map.put("Hrana", z.getHrana().getNaziv() + " (" + z.getHrana().getTip() + ")");
	        map.put("Staniste", z.getStaniste().getNaziv() + " (" + z.getStaniste().getTemperatura() + "°C)");
	        data.add(map);
	    }

	    JRBeanCollectionDataSource dataSource = new JRBeanCollectionDataSource(data);
	    InputStream inputStream = this.getClass().getResourceAsStream("/jasperreports/Enciklopedija2.jrxml");
	    JasperReport jasperReport = JasperCompileManager.compileReport(inputStream);

	    Map<String, Object> params = new HashMap<>();
	    params.put("nazivHrane", zivotinje.get(0).getHrana().getNaziv());

	    JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, params, dataSource);
	    inputStream.close();
	    return jasperPrint;
	}

	public Edukativnidogadjaj nadjiDogadjajPoId(int dogadjajId) {
		return er.findById(dogadjajId).orElse(null);
	}

	
}
