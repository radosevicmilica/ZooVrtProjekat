package com.example.demo.zaposleni1;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import model.Edukativnidogadjaj;
import model.Korisnik;
import model.Prijavanadogadjaj;
import net.sf.jasperreports.engine.JRException;
import net.sf.jasperreports.engine.JasperCompileManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;

@Service
public class EdukativniDogadjajService {

	@Autowired
	private EdukativniDogadjajRepository er;

	@Autowired
	private KorisnikRepo kr;

	@Autowired
	private PrijavaNaDogadjajRepository pr;

	public List<Edukativnidogadjaj> sviDogadjaji() {
		return er.findAll();
	}

	public List<Edukativnidogadjaj> samoNjegoviDogadjaji(int korisnikId) {
		return er.findByKorisnikId(korisnikId);
	}

	public Edukativnidogadjaj nadjiPoId(int id) {
		return er.findById(id).orElse(null);
	}

	public void sacuvaj(Edukativnidogadjaj dogadjaj) {
		er.save(dogadjaj);
	}

	public void obrisi(int id) {
		er.deleteById(id);
	}

	public Korisnik findById(int id) {
		return kr.findById(id).orElse(null);
	}

	public void sacuvajNoviDogadjaj(Edukativnidogadjaj dogadjaj) {
		er.save(dogadjaj);
	}

	public List<Korisnik> prijavljeniKorisniciZaDogadjaj(int dogadjajId) {
	    List<Prijavanadogadjaj> prijave = pr.findByEdukativnidogadjajId(dogadjajId);
	    List<Korisnik> korisnici = new ArrayList<>();
	    for (Prijavanadogadjaj prijava : prijave) {
	        korisnici.add(prijava.getKorisnik());
	    }
	    return korisnici;
	}


	public JasperPrint kreirajIzvestaj(Integer id) throws JRException, IOException {
		List<Korisnik> korisnici = prijavljeniKorisniciZaDogadjaj(id);
		JRBeanCollectionDataSource dataSource = new JRBeanCollectionDataSource(korisnici);
		InputStream inputStream = this.getClass().getResourceAsStream("/jasperreports/PosetiociDogadjaja.jrxml");
		JasperReport jasperReport = JasperCompileManager.compileReport(inputStream);
		Map<String, Object> params = new HashMap<String, Object>();
		params.put("nazivDogadjaja", er.findById(id).get().getNaziv());
		params.put("kapacitetDogadjaja", er.findById(id).get().getKapacitet());
		JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, params, dataSource);
		inputStream.close();
		return jasperPrint;
	}
	
	//Koristimo Object[] jer rezultat vraća više vrednosti po redu (npr. ime i broj), a nemamo poseban objekat za to

	public List<Object[]> brojDogadjajaPoZaposlenom() {
        return er.brojDogadjajaPoZaposlenom();
    }

	public List<Object[]> brojDogadjajaPoMesecu() {
	    return er.brojDogadjajaPoMesecu();
	}

}
