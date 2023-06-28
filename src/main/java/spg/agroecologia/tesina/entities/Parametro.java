package spg.agroecologia.tesina.entities;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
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
//	@Enumerated(EnumType.STRING)
	private String nombre;
	
	@Column(name="habilitado", nullable = false)
	private Boolean habilitado;
	

}
