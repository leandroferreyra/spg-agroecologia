package spg.agroecologia.tesina.entities;

import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.util.List;
import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name="quintas")
public class Quinta {
	
	
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long id;
	
	@Column(name="organizacion", nullable = false)
	private String organizacion;
	
	@Column(name="direccion", nullable = false)
	private String direccion;
	
	@Column(name="nombre_productor", nullable = false)
	private String nombreProductor;
	
	@Column(name="sello_garantia", nullable = false)
	private String selloGarantia;
	
	@Column(name="superficie_total_invernaculo", nullable = false)
	private Double superficieTotalInvernaculo;
	
	@Column(name="superficie_total_campo", nullable = false)
	private Double superficieTotalCampo;
	
	@Column(name="superficie_agro_invernaculo", nullable = false)
	private Double superficieAgroecologiaInvernaculo;
	
	@Column(name="superficie_agro_campo", nullable = false)
	private Double superficieAgroecologiaCampo;
	
	@Column(name="comentarios", nullable = true)
	private String comentarios;
	
	@Column(name="fecha_creacion", nullable = false)
	private LocalDate fechaCreacion;
	
	@Column(name="fecha_actualizacion", nullable = false)
	private LocalDate fechaActualizacion;
	
	@Column(name="usuario_operacion", nullable = false)
	private String usuarioOperacion;
	
    @OneToMany(mappedBy = "quinta", cascade = CascadeType.REMOVE)
    private List<Visita> visitas;
    
    @OneToMany(mappedBy = "quinta", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ImagenQuinta> imagenes;
    
    @Column(name="fecha_ultima_visita", nullable = true)
	private LocalDate fechaUltimaVisita;
	
}
