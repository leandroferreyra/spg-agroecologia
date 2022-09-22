package spg.agroecologia.tesina.entities;

import java.util.HashMap;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import lombok.Data;

@Data
@Entity
@Table(name="estrategias")
public class Estrategia {
	
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private Long id;
	
	private String nombre; 
	private String situacionEsperable; 
//	private Boolean situacionActual;
//	private String comentarios; 
//	private String sugerencia;
//	private String aspiracionFamiliar;
	

}
