package spg.agroecologia.tesina.entities;

import java.time.OffsetDateTime;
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
import javax.persistence.OneToMany;
import javax.persistence.Table;

import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

import com.fasterxml.jackson.annotation.JsonIgnore;

import lombok.Data;

@Data
@Entity
@Table(name="quintas")
public class Quinta {
	
	
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long id;
	
	@Column(name="nombre_quinta", nullable = false)
	private String nombreQuinta;
	
	@Column(name="direccion", nullable = false)
	private String direccion;
	
	@Column(name="nombre_productor", nullable = false)
	private String nombreProductor;
	
	@Column(name="superficie_total_invernaculo", nullable = false)
	private int superficieTotalInvernaculo;
	
	@Column(name="superficie_total_campo", nullable = false)
	private int superficieTotalCampo;
	
	@Column(name="superficie_agro_invernaculo", nullable = false)
	private int superficieAgroecologiaInvernaculo;
	
	@Column(name="superficie_agro_campo", nullable = false)
	private int superficieAgroecologiaCampo;
	
	@Column(name="comentarios", nullable = true)
	private String comentarios;
	
	@Column(name="fecha_creacion", nullable = false)
	private OffsetDateTime fechaCreacion;
	
	@Column(name="fecha_actualizacion", nullable = false)
	private OffsetDateTime fechaActualizacion;
	
	@Column(name="usuario_operacion", nullable = false)
	private String usuarioOperacion;
	
    @OneToMany(mappedBy = "quinta", cascade = CascadeType.REMOVE)
    private List<Visita> visitas;
    
    @OneToMany(mappedBy = "quinta", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ImagenQuinta> imagenes;
    
	
}
