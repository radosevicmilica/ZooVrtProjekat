package model;

import java.io.Serializable;
import jakarta.persistence.*;


/**
 * The persistent class for the zivotinja database table.
 * 
 */
@Entity
@NamedQuery(name="Zivotinja.findAll", query="SELECT z FROM Zivotinja z")
public class Zivotinja implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int id;

	private String ime;

	private int starost;

	private String vrsta;

	//bi-directional many-to-one association to Hrana
	@ManyToOne
	@JoinColumn(name="ishrana_id")
	private Hrana hrana;

	//bi-directional many-to-one association to Staniste
	@ManyToOne
	private Staniste staniste;

	public Zivotinja() {
	}

	public int getId() {
		return this.id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getIme() {
		return this.ime;
	}

	public void setIme(String ime) {
		this.ime = ime;
	}

	public int getStarost() {
		return this.starost;
	}

	public void setStarost(int starost) {
		this.starost = starost;
	}

	public String getVrsta() {
		return this.vrsta;
	}

	public void setVrsta(String vrsta) {
		this.vrsta = vrsta;
	}

	public Hrana getHrana() {
		return this.hrana;
	}

	public void setHrana(Hrana hrana) {
		this.hrana = hrana;
	}

	public Staniste getStaniste() {
		return this.staniste;
	}

	public void setStaniste(Staniste staniste) {
		this.staniste = staniste;
	}

}