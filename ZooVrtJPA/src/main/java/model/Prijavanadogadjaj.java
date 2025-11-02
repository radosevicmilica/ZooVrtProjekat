package model;

import java.io.Serializable;
import jakarta.persistence.*;


/**
 * The persistent class for the prijavanadogadjaj database table.
 * 
 */
@Entity
@NamedQuery(name="Prijavanadogadjaj.findAll", query="SELECT p FROM Prijavanadogadjaj p")
public class Prijavanadogadjaj implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int id;

	//bi-directional many-to-one association to Edukativnidogadjaj
	@ManyToOne
	@JoinColumn(name="edukativni_dogadjaj_id")
	private Edukativnidogadjaj edukativnidogadjaj;

	//bi-directional many-to-one association to Korisnik
	@ManyToOne
	private Korisnik korisnik;

	public Prijavanadogadjaj() {
	}

	public int getId() {
		return this.id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public Edukativnidogadjaj getEdukativnidogadjaj() {
		return this.edukativnidogadjaj;
	}

	public void setEdukativnidogadjaj(Edukativnidogadjaj edukativnidogadjaj) {
		this.edukativnidogadjaj = edukativnidogadjaj;
	}

	public Korisnik getKorisnik() {
		return this.korisnik;
	}

	public void setKorisnik(Korisnik korisnik) {
		this.korisnik = korisnik;
	}

}