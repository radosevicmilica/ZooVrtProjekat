package com.example.demo.prijava.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public class KorisnikDTO {
	
	@NotBlank(message = "Korisničko ime je obavezno")
    private String korisnickoIme;

	//[\w\.-] bilo koje slovo, cifra ili donja crta, tacka, crtica pre @
    @NotBlank(message = "Email je obavezan")
    @Pattern(
        regexp = "^[\\w\\.-]+@[\\w\\.-]+\\.(com|rs|net|org)$", 
        message = "Email mora biti validan i završavati se sa .com, .rs, .net ili .org"
    )
    private String email;

    //(?=.*[A-Z]) – negde mora biti veliko slovo, ? je bukvalno pogledaj unapred
    //(?=.*\d) – negde mora biti cifra
    @NotBlank(message = "Lozinka je obavezna")
    @Size(min = 5, message = "Lozinka mora imati najmanje 5 znakova")
    @Pattern(
        regexp = "^(?=.*[A-Z])(?=.*\\d).+$", 
        message = "Lozinka mora sadržati bar jedno veliko slovo i jedan broj"
    )
    private String lozinka;

    @NotBlank(message = "Uloga je obavezna")
    private String uloga;


	public String getKorisnickoIme() {
		return korisnickoIme;
	}

	public void setKorisnickoIme(String korisnickoIme) {
		this.korisnickoIme = korisnickoIme;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getLozinka() {
		return lozinka;
	}

	public void setLozinka(String lozinka) {
		this.lozinka = lozinka;
	}

	public String getUloga() {
		return uloga;
	}

	public void setUloga(String uloga) {
		this.uloga = uloga;
	}
    
    
}
