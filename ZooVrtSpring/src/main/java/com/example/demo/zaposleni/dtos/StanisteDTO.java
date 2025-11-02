package com.example.demo.zaposleni.dtos;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public class StanisteDTO {

	@NotEmpty(message = "Naziv staništa je obavezan.")
	@Size(max = 50, message = "Naziv staništa ne može biti duži od 50 karaktera.")
	@Pattern(regexp = "^[a-zA-Z]+$", message = "Naziv staništa može sadržati samo slova.")
	private String naziv;

	@NotNull(message = "Temperatura je obavezna.")
	@Min(value = -50, message = "Temperatura mora biti veća od -50.")
	@Max(value = 50, message = "Temperatura ne može biti veća od 50.")
	private Double temperatura;

	@NotNull(message = "Velicina staništa je obavezna.")
	@Min(value = 1, message = "Velicina staništa mora biti veća od 0.")
	private Integer velicina;

	@NotEmpty(message = "Tip staništa je obavezan.")
	private String tip;

    public String getNaziv() {
        return naziv;
    }

    public void setNaziv(String naziv) {
        this.naziv = naziv;
    }

    public Double getTemperatura() {
        return temperatura;
    }

    public void setTemperatura(Double temperatura) {
        this.temperatura = temperatura;
    }

    public Integer getVelicina() {
        return velicina;
    }

    public void setVelicina(Integer velicina) {
        this.velicina = velicina;
    }

    public String getTip() {
        return tip;
    }

    public void setTip(String tip) {
        this.tip = tip;
    }
}
