package com.example.demo.odjava;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/odjava/")
public class OdjavaController {

	@GetMapping("odjava")
    public String logout(HttpServletRequest request) {
        HttpSession session = request.getSession(false);
        if (session != null) {
            session.invalidate(); //briše sve podatke iz sesije i efektivno odjavljuje korisnika
        }
        return "prijava/login";
    }
}
