package spg.agroecologia.tesina.entities;

import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToMany;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import lombok.Data;
import spg.agroecologia.tesina.enums.EstadoVisita;
import spg.agroecologia.tesina.enums.RolNombre;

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
	
    @ManyToMany(mappedBy = "visitas")
    private List<Usuario> integrantes = Collections.emptyList();

	@OneToMany(mappedBy = "visita", cascade = CascadeType.ALL, orphanRemoval = true)
	private List<VisitaParametro> parametros = new ArrayList<>();
	
    @OneToMany(mappedBy = "visita", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ImagenVisita> imagenes;
    
	@Column(name = "comentario_imagenes", nullable = true)
	private String comentarioImagenes;

	@Enumerated(EnumType.STRING)
	private EstadoVisita estado;

}
