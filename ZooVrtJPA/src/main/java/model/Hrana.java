package model;

import java.io.Serializable;
import jakarta.persistence.*;
import java.util.List;


/**
 * The persistent class for the hrana database table.
 * 
 */
@Entity
@NamedQuery(name="Hrana.findAll", query="SELECT h FROM Hrana h")
public class Hrana implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int id;

	private int kolicina;

	private String naziv;

	private String tip;

	//bi-directional many-to-one association to Zivotinja
	@OneToMany(mappedBy="hrana")
	private List<Zivotinja> zivotinjas;

	public Hrana() {
	}

	public int getId() {
		return this.id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public int getKolicina() {
		return this.kolicina;
	}

	public void setKolicina(int kolicina) {
		this.kolicina = kolicina;
	}

	public String getNaziv() {
		return this.naziv;
	}

	public void setNaziv(String naziv) {
		this.naziv = naziv;
	}

	public String getTip() {
		return this.tip;
	}

	public void setTip(String tip) {
		this.tip = tip;
	}

	public List<Zivotinja> getZivotinjas() {
		return this.zivotinjas;
	}

	public void setZivotinjas(List<Zivotinja> zivotinjas) {
		this.zivotinjas = zivotinjas;
	}

	public Zivotinja addZivotinja(Zivotinja zivotinja) {
		getZivotinjas().add(zivotinja);
		zivotinja.setHrana(this);

		return zivotinja;
	}

	public Zivotinja removeZivotinja(Zivotinja zivotinja) {
		getZivotinjas().remove(zivotinja);
		zivotinja.setHrana(null);

		return zivotinja;
	}

}