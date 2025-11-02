package model;

import java.io.Serializable;
import jakarta.persistence.*;
import java.util.Date;
import java.util.List;


/**
 * The persistent class for the korisnik database table.
 * 
 */
@Entity
@NamedQuery(name="Korisnik.findAll", query="SELECT k FROM Korisnik k")
public class Korisnik implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int id;

	@Temporal(TemporalType.DATE)
	@Column(name="datum_registracije")
	private Date datumRegistracije;

	private String email;

	@Column(name="korisnicko_ime")
	private String korisnickoIme;

	private String lozinka;

	//bi-directional many-to-one association to Edukativnidogadjaj
	@OneToMany(mappedBy="korisnik")
	private List<Edukativnidogadjaj> edukativnidogadjajs;

	//bi-directional many-to-one association to Uloga
	@ManyToOne
	private Uloga uloga;

	//bi-directional many-to-one association to Prijavanadogadjaj
	@OneToMany(mappedBy="korisnik")
	private List<Prijavanadogadjaj> prijavanadogadjajs;

	//bi-directional many-to-one association to Ulaznica
	@OneToMany(mappedBy="korisnik")
	private List<Ulaznica> ulaznicas;

	public Korisnik() {
	}

	public int getId() {
		return this.id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public Date getDatumRegistracije() {
		return this.datumRegistracije;
	}

	public void setDatumRegistracije(Date datumRegistracije) {
		this.datumRegistracije = datumRegistracije;
	}

	public String getEmail() {
		return this.email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getKorisnickoIme() {
		return this.korisnickoIme;
	}

	public void setKorisnickoIme(String korisnickoIme) {
		this.korisnickoIme = korisnickoIme;
	}

	public String getLozinka() {
		return this.lozinka;
	}

	public void setLozinka(String lozinka) {
		this.lozinka = lozinka;
	}

	public List<Edukativnidogadjaj> getEdukativnidogadjajs() {
		return this.edukativnidogadjajs;
	}

	public void setEdukativnidogadjajs(List<Edukativnidogadjaj> edukativnidogadjajs) {
		this.edukativnidogadjajs = edukativnidogadjajs;
	}

	public Edukativnidogadjaj addEdukativnidogadjaj(Edukativnidogadjaj edukativnidogadjaj) {
		getEdukativnidogadjajs().add(edukativnidogadjaj);
		edukativnidogadjaj.setKorisnik(this);

		return edukativnidogadjaj;
	}

	public Edukativnidogadjaj removeEdukativnidogadjaj(Edukativnidogadjaj edukativnidogadjaj) {
		getEdukativnidogadjajs().remove(edukativnidogadjaj);
		edukativnidogadjaj.setKorisnik(null);

		return edukativnidogadjaj;
	}

	public Uloga getUloga() {
		return this.uloga;
	}

	public void setUloga(Uloga uloga) {
		this.uloga = uloga;
	}

	public List<Prijavanadogadjaj> getPrijavanadogadjajs() {
		return this.prijavanadogadjajs;
	}

	public void setPrijavanadogadjajs(List<Prijavanadogadjaj> prijavanadogadjajs) {
		this.prijavanadogadjajs = prijavanadogadjajs;
	}

	public Prijavanadogadjaj addPrijavanadogadjaj(Prijavanadogadjaj prijavanadogadjaj) {
		getPrijavanadogadjajs().add(prijavanadogadjaj);
		prijavanadogadjaj.setKorisnik(this);

		return prijavanadogadjaj;
	}

	public Prijavanadogadjaj removePrijavanadogadjaj(Prijavanadogadjaj prijavanadogadjaj) {
		getPrijavanadogadjajs().remove(prijavanadogadjaj);
		prijavanadogadjaj.setKorisnik(null);

		return prijavanadogadjaj;
	}

	public List<Ulaznica> getUlaznicas() {
		return this.ulaznicas;
	}

	public void setUlaznicas(List<Ulaznica> ulaznicas) {
		this.ulaznicas = ulaznicas;
	}

	public Ulaznica addUlaznica(Ulaznica ulaznica) {
		getUlaznicas().add(ulaznica);
		ulaznica.setKorisnik(this);

		return ulaznica;
	}

	public Ulaznica removeUlaznica(Ulaznica ulaznica) {
		getUlaznicas().remove(ulaznica);
		ulaznica.setKorisnik(null);

		return ulaznica;
	}

}