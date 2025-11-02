package com.example.demo.security;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import model.Korisnik;

@Service
public class EmailService {

    @Autowired
    private JavaMailSender mailSender;

    public void posaljiDobrodoslicu(Korisnik korisnik) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(korisnik.getEmail());
        message.setSubject("Dobrodošli u Zoo vrt!");
        message.setText("Poštovani " + korisnik.getKorisnickoIme() + ",\n\n"
                + "Vaša registracija je uspešno obavljena.\n"
                + "Hvala što ste se pridružili našem interaktivnom Zoo vrtu!");

        mailSender.send(message);
    }
    
    public void posaljiPotvrduPrijave(Korisnik korisnik, String nazivDogadjaja, String datumDogadjaja) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(korisnik.getEmail());
        message.setSubject("Potvrda prijave na događaj");
        message.setText("Poštovani " + korisnik.getKorisnickoIme() + ",\n\n"
                + "Uspešno ste prijavljeni na događaj: " + nazivDogadjaja + "\n"
                + "Datum održavanja: " + datumDogadjaja + "\n\n"
                + "Hvala što učestvujete u našim edukativnim događajima!");
        mailSender.send(message);
    }
}

