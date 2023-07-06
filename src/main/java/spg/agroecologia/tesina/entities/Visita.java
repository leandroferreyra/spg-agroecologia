package spg.agroecologia.tesina.entities;

import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.ElementCollection;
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

	@ManyToOne
	@JoinColumn(name = "quinta_id")
	private Quinta quinta;

	@Column(name = "fecha_creacion", nullable = false)
	private OffsetDateTime fechaCreacion;

	@Column(name = "fecha_actualizacion", nullable = false)
	private OffsetDateTime fechaActualizacion;

	@Column(name = "fecha_visita", nullable = false)
	private OffsetDateTime fechaVisita;

	@Column(name = "usuario_operacion", nullable = false)
	private String usuarioOperacion;

//	@ManyToMany
//	@JoinTable(name = "visitas_usuarios", joinColumns = @JoinColumn(name = "visita_id"), inverseJoinColumns = @JoinColumn(name = "usuario_id"))
//	private List<Usuario> usuarios;

//	@ElementCollection
//	@Column(name = "usuario")
//	private List<String> usuariosVisita;
	
	@Column(name = "integrantes", nullable = false)
	private String integrantes;

	@OneToMany(mappedBy = "visita", cascade = CascadeType.ALL, orphanRemoval = true)
	private List<VisitaParametro> parametros = new ArrayList<>();

}
