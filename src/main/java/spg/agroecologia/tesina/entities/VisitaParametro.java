package spg.agroecologia.tesina.entities;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import lombok.Data;
import spg.agroecologia.tesina.dtos.requests.ParametroEnum;

@Data
@Entity
@Table(name = "visita_parametros")
public class VisitaParametro {
	
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "visita_id")
    private Visita visita;

    @ManyToOne
     @JoinColumn(name = "parametro_id")
    private Parametro parametro;
	
	@Column(name="nombre", nullable = false)
//	@Enumerated(EnumType.STRING)
	private String nombre;
	
	@Column(name="cumple", nullable = false)
	private boolean cumple;
	
	@Column(name="comentarios", nullable = true)
	private String comentarios;
	
	@Column(name="aspiraciones_familiares", nullable = true)
	private String aspiracionesFamiliares;
	
	@Column(name="sugerencias", nullable = true)
	private String sugerencias;

}
