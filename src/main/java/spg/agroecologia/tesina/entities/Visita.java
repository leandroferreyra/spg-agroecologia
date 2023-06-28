package spg.agroecologia.tesina.entities;

import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.JoinTable;
import javax.persistence.ManyToMany;
import javax.persistence.ManyToOne;
import javax.persistence.MapKeyColumn;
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
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

//	@ManyToOne(fetch = FetchType.LAZY, optional = false)
//	@JoinColumn(name = "quinta_id", nullable = false)
//	@JsonIgnore
//	private Quinta quinta;

	@ManyToOne
	@JoinColumn(name = "quinta_id")
	private Quinta quinta;

	@Column(name="fecha_creacion", nullable = false)
	private OffsetDateTime fechaCreacion;
	
	@Column(name="fecha_actualizacion", nullable = false)
	private OffsetDateTime fechaActualizacion;
	
	@Column(name="usuario_operacion", nullable = false)
	private String usuarioOperacion;

//	@OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
//	@JoinColumn(name = "visita_id")
//	@MapKeyColumn(name = "parametro_nombre")
//	private Map<String, Parametro> parametros;

	@ManyToMany
	@JoinTable(name = "visitas_usuarios", joinColumns = @JoinColumn(name = "visita_id"), inverseJoinColumns = @JoinColumn(name = "usuario_id"))
	private List<Usuario> usuarios;
	
    @OneToMany(mappedBy = "visita", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<VisitaParametro> parametros = new ArrayList<>();

	// Mejorar la biodiversidad

//	private Boolean rotacionBiodiversidad;
//	private String comentariosRotacionBiodiversidad;
//	private String aspiracionRotacionBiodiversidad;
//	private String sugerenciaRotacionBiodiversidad;
//	
//	private Boolean verdurasVariadasCampo;
//	private String comentariosVerdurasVariadasCampo;
//	private String aspiracionVerdurasVariadasCampo;
//	private String sugerenciaVerdurasVariadasCampo;
//	
//	private Boolean verdurasVariadasInvernaculo;
//	private String comentariosVerdurasVariadasInvernaculo;
//	private String aspiracionVerdurasVariadasInvernaculo;
//	private String sugerenciaVerdurasVariadasInvernaculo;
//	
//	private Boolean combinaciones;
//	private String comentariosCombinaciones;
//	private String aspiracionCombinaciones;
//	private String sugerenciaCombinaciones;
//	
//	private Boolean barrerasCampo;
//	private String comentariosBarrerasCampo;
//	private String aspiracionBarrerasCampo;
//	private String sugerenciaBarrerasCampo;
//	
//	private Boolean barrerasInvernaculo;
//	private String comentariosBarrerasInvernaculo;
//	private String aspiracionBarrerasInvernaculo;
//	private String sugerenciaBarrerasInvernaculo;
//	
//	private Boolean corredorBiologicoCampo;
//	private String comentariosCorredorBiologicoCampo;
//	private String aspiracionCorredorBiologicoCampo;
//	private String sugerenciaCorredorBiologicoCampo;
//	
//	private Boolean corredorBiologicoInvernaculo;
//	private String comentariosCorredorBiologicoInvernaculo;
//	private String aspiracionCorredorBiologicoInvernaculo;
//	private String sugerenciaCorredorBiologicoInvernaculo;

	// Fortalecimiento de la nutrición, de la estructura y vida del suelo

//	private Boolean coberturaVegetal;
//	private String comentariosCoberturaVegetal;
//	private String aspiracionCoberturaVegetal;
//	private String sugerenciaCoberturaVegetal;
//	
//	private Boolean abonoVerde;
//	private String comentariosAbonoVerde;
//	private String aspiracionAbonoVerde;
//	private String sugerenciaAbonoVerde;
//	
//	private Boolean incorporacionAbonos;
//	private String comentariosIncorporacionAbonos;
//	private String aspiracionIncorporacionAbonos;
//	private String sugerenciaIncorporacionAbonos;
//	
//	private Boolean rotacionFortalecimiento;
//	private String comentariosRotacionFortalecimiento;
//	private String aspiracionRotacionFortalecimiento;
//	private String sugerenciaRotacionFortalecimiento;
//
//	private Boolean observacionDirecta;
//	private String comentariosObservacionDirecta;
//	private String aspiracionObservacionDirecta;
//	private String sugerenciaObservacionDirecta;

}
