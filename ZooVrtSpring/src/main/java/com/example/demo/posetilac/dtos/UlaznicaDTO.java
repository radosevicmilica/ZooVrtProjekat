package com.example.demo.posetilac.dtos;

import java.util.Date;

import org.springframework.format.annotation.DateTimeFormat;

import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class UlaznicaDTO {

	private double cena;
	
	@NotNull(message="Datum rezervacije ne sme biti null.")
	@FutureOrPresent(message = "Datum rezervacije mora biti današnji ili budući.")
	@DateTimeFormat(pattern="yyyy-MM-dd")
	private Date datumKupovine;
	
	@NotBlank(message = "Tip ulaznice je obavezan.")
	private String tip;
	
	public UlaznicaDTO() {
	}

	public double getCena() {
		return cena;
	}

	public void setCena(double cena) {
		this.cena = cena;
	}

	public Date getDatumKupovine() {
		return datumKupovine;
	}

	public void setDatumKupovine(Date datumKupovine) {
		this.datumKupovine = datumKupovine;
	}

	public String getTip() {
		return tip;
	}

	public void setTip(String tip) {
		this.tip = tip;
	}
	
	
}
