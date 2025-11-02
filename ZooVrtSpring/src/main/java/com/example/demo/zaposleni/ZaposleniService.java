package com.example.demo.zaposleni;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.zaposleni.dtos.HranaDTO;
import com.example.demo.zaposleni.dtos.StanisteDTO;

import model.Hrana;
import model.Staniste;
import model.Zivotinja;

@Service
public class ZaposleniService {

	@Autowired
	private ZivotinjaRepository zr;
	
	@Autowired
	private HranaRepository hr;
	
	@Autowired
	private StanisteRepository sr;
	
	public List<Zivotinja> sveZivotinje(){
		return zr.findAll();
	}
	
	public Zivotinja nadjiZivotinjuPoId(int id) {
	    return zr.findById(id).orElse(null);
	}

	public void sacuvajZivotinju(Zivotinja zivotinja) {
	    zr.save(zivotinja);
	}
	
	public List<Zivotinja> pretraziZivotinje(int stanisteId, int hranaId) {
	    return zr.pretraziZivotinje(stanisteId, hranaId);
	}
	
	public List<Hrana> svaHrana(){
		return hr.findAll();
	}
	
	public List<Staniste> svaStanista(){
		return sr.findAll();
	}
	
	public void obrisiZivotinju(int id) {
	    zr.deleteById(id);
	}

	public Staniste nadjiStanistePoId(int id) {
	    return sr.findById(id).orElse(null);
	}
	
	public void dodajStaniste(StanisteDTO stanisteDTO) {
        Staniste staniste = new Staniste();
        staniste.setNaziv(stanisteDTO.getNaziv());
        staniste.setTemperatura(stanisteDTO.getTemperatura());
        staniste.setVelicina(stanisteDTO.getVelicina());
        staniste.setTip(stanisteDTO.getTip());
        staniste.setBrojZivotinja(0);

        sr.save(staniste);
    }
	
	public Hrana nadjiHranaPoId(int id) {
	    return hr.findById(id).orElse(null);
	}
	
	public void dodajHranu(HranaDTO hranaDTO) {
        Hrana hrana = new Hrana();
        hrana.setNaziv(hranaDTO.getNaziv());
        hrana.setKolicina(hranaDTO.getKolicina());
        hrana.setTip(hranaDTO.getTip());

        hr.save(hrana);
    }

}
