package spg.agroecologia.tesina.entities;

import java.time.OffsetDateTime;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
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
import javax.persistence.Table;


import lombok.Data;

@Data
@Entity
@Table(name="usuarios")
public class Usuario {

	@Id
	@GeneratedValue(strategy=GenerationType.AUTO)
	private Long id;

	@Column(name = "nombre", nullable = false)
	private String nombre;
	
	@Column(name="email", nullable = false)
	private String email;
	
	@Column(name="organizacion", nullable = true)
	private String organizacion;
	
	@Column(name="password", nullable = false)
	private String password;
	
	@Column(name="estado", nullable = false)
	private Boolean estado;
	
	@Column(name="celular", nullable = false)
	private String celular;
	
	@ManyToMany(fetch = FetchType.EAGER)
	@JoinTable(name="usuario_rol", joinColumns = @JoinColumn(name="usuario_id"), 
								   inverseJoinColumns = @JoinColumn(name="rol_id"))
	private Set<Rol> roles = new HashSet<>();

	@Column(name="fecha_creacion", nullable = false)
	private OffsetDateTime fechaCreacion;
	
	@Column(name="fecha_actualizacion", nullable = false)
	private OffsetDateTime fechaActualizacion;
	
    @ManyToOne
    @JoinColumn(name = "posicion_id", referencedColumnName = "id")
    private Posicion posicion;
    
    @ManyToMany(fetch = FetchType.EAGER, cascade = {CascadeType.ALL, CascadeType.REMOVE})
    @JoinTable(
        name = "usuario_visita",
        joinColumns = { @JoinColumn(name = "usuario_id") },
        inverseJoinColumns = { @JoinColumn(name = "visita_id") }
    )
    private List<Visita> visitas = Collections.emptyList();


	
}
