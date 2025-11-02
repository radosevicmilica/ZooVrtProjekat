package com.example.demo.zaposleni.dtos;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public class ZivotinjeDTO {

    @NotBlank(message = "Ime ne može biti prazno.")
    @Size(min = 2, max = 50, message = "Ime mora imati između 2 i 50 karaktera.")
    @Pattern(regexp = "^[a-zA-Z\\s]+$", message = "Ime može sadržati samo slova i razmake.")
    private String ime;

    @NotNull(message = "Starost mora biti uneta.")
    @Min(value = 0, message = "Starost ne može biti negativna.")
    private Integer starost;

    @NotBlank(message = "Vrsta ne može biti prazna.")
    private String vrsta;

    @NotNull(message = "Morate odabrati stanište.")
    private Integer stanisteId;

    @NotNull(message = "Morate odabrati hranu.")
    private Integer hranaId;

    public String getIme() {
        return ime;
    }

    public void setIme(String ime) {
        this.ime = ime;
    }

    public Integer getStarost() {
        return starost;
    }

    public void setStarost(Integer starost) {
        this.starost = starost;
    }

    public String getVrsta() {
        return vrsta;
    }

    public void setVrsta(String vrsta) {
        this.vrsta = vrsta;
    }

    public Integer getStanisteId() {
        return stanisteId;
    }

    public void setStanisteId(Integer stanisteId) {
        this.stanisteId = stanisteId;
    }

    public Integer getHranaId() {
        return hranaId;
    }

    public void setHranaId(Integer hranaId) {
        this.hranaId = hranaId;
    }
}
