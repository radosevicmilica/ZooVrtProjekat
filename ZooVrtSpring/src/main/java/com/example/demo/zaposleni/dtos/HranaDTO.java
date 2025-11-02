package com.example.demo.zaposleni.dtos;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public class HranaDTO {

	@NotEmpty(message = "Naziv hrane ne može biti prazan.")
    @Size(min = 2, max = 50, message = "Naziv hrane mora imati između 2 i 50 karaktera.")
    @Pattern(regexp = "^[a-zA-Z]+$", message = "Naziv hrane može sadržati samo slova.")
    private String naziv;

    @NotNull(message = "Količina je obavezna.")
    @Min(value = 1, message = "Količina mora biti najmanje 1 kg.")
    private Integer kolicina;

    @NotBlank(message = "Tip hrane je obavezan.")
    private String tip;

    public HranaDTO() {
    }

    public String getNaziv() {
        return naziv;
    }

    public void setNaziv(String naziv) {
        this.naziv = naziv;
    }

    public Integer getKolicina() {
        return kolicina;
    }

    public void setKolicina(Integer kolicina) {
        this.kolicina = kolicina;
    }

    public String getTip() {
        return tip;
    }

    public void setTip(String tip) {
        this.tip = tip;
    }
}
