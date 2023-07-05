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
@Table(name="parametros")
public class Parametro {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Column(name="nombre", nullable = false)
	private String nombre;
	
	@Column(name="situacion_esperable", nullable = false) 
	private String situacionEsperable;
	
//	@Column(name="principio_agroecologico", nullable = false) 
//	private String principioAgroecologico;
	
	@Column(name="habilitado", nullable = false)
	private Boolean habilitado;
	
    @ManyToOne
    @JoinColumn(name = "principio_agroecologico_id")
    private PrincipioAgroecologico principioAgroecologico;
	

}
