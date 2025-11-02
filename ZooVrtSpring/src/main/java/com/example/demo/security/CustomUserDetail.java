package com.example.demo.security;

import java.util.ArrayList;
import java.util.Collection;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import model.Korisnik;

public class CustomUserDetail implements UserDetails{

	private Korisnik kor;

	public Korisnik getKorisnik() {
		return kor;
	}
	public void setKorisnik(Korisnik k) {
		this.kor = k;
	}
	public CustomUserDetail(Korisnik k) {
		this.kor = k;
	}
	
	@Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
		Collection<SimpleGrantedAuthority> authorities = new ArrayList<SimpleGrantedAuthority>();
		authorities.add(new SimpleGrantedAuthority("ROLE_" + kor.getUloga().getNaziv().toUpperCase())); 
		//Spring Security koristi ovo da odluči ko sme da pristupi kojim URL-ovima
		return authorities;
    }
	@Override
	public String getPassword() {
		// TODO Auto-generated method stub
		return kor.getLozinka(); //za login autentifikaciju
	}
	@Override
	public String getUsername() {
		// TODO Auto-generated method stub
		return kor.getKorisnickoIme(); //za login autentifikaciju
	}
	@Override
	public boolean isEnabled() {
		// TODO Auto-generated method stub
		return true;
	}
	@Override
	public boolean isAccountNonExpired() {
		// TODO Auto-generated method stub
		return true;
	}

	@Override
	public boolean isAccountNonLocked() {
		// TODO Auto-generated method stub
		return true;
	}

	@Override
	public boolean isCredentialsNonExpired() {
		// TODO Auto-generated method stub
		return true;
	}

}


