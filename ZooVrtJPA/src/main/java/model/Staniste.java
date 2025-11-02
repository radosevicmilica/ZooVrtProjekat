package model;

import java.io.Serializable;
import jakarta.persistence.*;
import java.util.List;


/**
 * The persistent class for the staniste database table.
 * 
 */
@Entity
@NamedQuery(name="Staniste.findAll", query="SELECT s FROM Staniste s")
public class Staniste implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int id;

	@Column(name="broj_zivotinja")
	private int brojZivotinja;

	private String naziv;

	private double temperatura;

	private String tip;

	private int velicina;

	//bi-directional many-to-one association to Zivotinja
	@OneToMany(mappedBy="staniste")
	private List<Zivotinja> zivotinjas;

	public Staniste() {
	}

	public int getId() {
		return this.id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public int getBrojZivotinja() {
		return this.brojZivotinja;
	}

	public void setBrojZivotinja(int brojZivotinja) {
		this.brojZivotinja = brojZivotinja;
	}

	public String getNaziv() {
		return this.naziv;
	}

	public void setNaziv(String naziv) {
		this.naziv = naziv;
	}

	public double getTemperatura() {
		return this.temperatura;
	}

	public void setTemperatura(double temperatura) {
		this.temperatura = temperatura;
	}

	public String getTip() {
		return this.tip;
	}

	public void setTip(String tip) {
		this.tip = tip;
	}

	public int getVelicina() {
		return this.velicina;
	}

	public void setVelicina(int velicina) {
		this.velicina = velicina;
	}

	public List<Zivotinja> getZivotinjas() {
		return this.zivotinjas;
	}

	public void setZivotinjas(List<Zivotinja> zivotinjas) {
		this.zivotinjas = zivotinjas;
	}

	public Zivotinja addZivotinja(Zivotinja zivotinja) {
		getZivotinjas().add(zivotinja);
		zivotinja.setStaniste(this);

		return zivotinja;
	}

	public Zivotinja removeZivotinja(Zivotinja zivotinja) {
		getZivotinjas().remove(zivotinja);
		zivotinja.setStaniste(null);

		return zivotinja;
	}

}