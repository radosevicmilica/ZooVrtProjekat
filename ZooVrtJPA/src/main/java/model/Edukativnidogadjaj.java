package model;

import java.io.Serializable;
import jakarta.persistence.*;
import java.util.Date;
import java.util.List;


/**
 * The persistent class for the edukativnidogadjaj database table.
 * 
 */
@Entity
@NamedQuery(name="Edukativnidogadjaj.findAll", query="SELECT e FROM Edukativnidogadjaj e")
public class Edukativnidogadjaj implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int id;

	@Temporal(TemporalType.DATE)
	@Column(name="datum_odrzavanja")
	private Date datumOdrzavanja;

	private int kapacitet;

	private String naziv;

	@Lob
	private String opis;

	//bi-directional many-to-one association to Korisnik
	@ManyToOne
	private Korisnik korisnik;

	//bi-directional many-to-one association to Prijavanadogadjaj
	@OneToMany(mappedBy="edukativnidogadjaj")
	private List<Prijavanadogadjaj> prijavanadogadjajs;

	public Edukativnidogadjaj() {
	}

	public int getId() {
		return this.id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public Date getDatumOdrzavanja() {
		return this.datumOdrzavanja;
	}

	public void setDatumOdrzavanja(Date datumOdrzavanja) {
		this.datumOdrzavanja = datumOdrzavanja;
	}

	public int getKapacitet() {
		return this.kapacitet;
	}

	public void setKapacitet(int kapacitet) {
		this.kapacitet = kapacitet;
	}

	public String getNaziv() {
		return this.naziv;
	}

	public void setNaziv(String naziv) {
		this.naziv = naziv;
	}

	public String getOpis() {
		return this.opis;
	}

	public void setOpis(String opis) {
		this.opis = opis;
	}

	public Korisnik getKorisnik() {
		return this.korisnik;
	}

	public void setKorisnik(Korisnik korisnik) {
		this.korisnik = korisnik;
	}

	public List<Prijavanadogadjaj> getPrijavanadogadjajs() {
		return this.prijavanadogadjajs;
	}

	public void setPrijavanadogadjajs(List<Prijavanadogadjaj> prijavanadogadjajs) {
		this.prijavanadogadjajs = prijavanadogadjajs;
	}

	public Prijavanadogadjaj addPrijavanadogadjaj(Prijavanadogadjaj prijavanadogadjaj) {
		getPrijavanadogadjajs().add(prijavanadogadjaj);
		prijavanadogadjaj.setEdukativnidogadjaj(this);

		return prijavanadogadjaj;
	}

	public Prijavanadogadjaj removePrijavanadogadjaj(Prijavanadogadjaj prijavanadogadjaj) {
		getPrijavanadogadjajs().remove(prijavanadogadjaj);
		prijavanadogadjaj.setEdukativnidogadjaj(null);

		return prijavanadogadjaj;
	}

}