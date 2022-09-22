package spg.agroecologia.tesina.entities;

import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.JoinTable;
import javax.persistence.ManyToMany;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.Table;

import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

import com.fasterxml.jackson.annotation.JsonIgnore;

import lombok.Data;

@Data
@Entity
@Table(name = "visitas")
public class Visita {

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private Long id;

	@ManyToOne(fetch = FetchType.EAGER, optional = false)
	@JoinColumn(name = "quinta_id", nullable = false)
	@OnDelete(action = OnDeleteAction.CASCADE)
	@JsonIgnore
	private Quinta quinta;
	private OffsetDateTime fechaCreacion;
	
//	@ManyToMany(fetch = FetchType.EAGER)
//	@JoinTable(name="visita_estrategia", joinColumns = @JoinColumn(name="visita_id"), 
//								   inverseJoinColumns = @JoinColumn(name="estrategia_id"))
//	private List<Estrategia> estrategias = new ArrayList<>();

	// Mejorar la biodiversidad

	private Boolean rotacionBiodiversidad;
	private Boolean verdurasVariadas;
	private Boolean combinaciones;
	private Boolean barreras;
	private Boolean corredorBiologico;

	// Fortalecimiento de la nutrición, de la estructura y vida del suelo

	private Boolean coberturaVegetal;
	private Boolean abonoVerde;
	private Boolean incorporacionAbonos;
	private Boolean rotacionFortalecimiento;
	private Boolean observacionDirecta;

}
