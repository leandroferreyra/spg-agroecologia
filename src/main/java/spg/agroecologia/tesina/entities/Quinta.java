package spg.agroecologia.tesina.entities;

import java.time.OffsetDateTime;
import java.util.Set;

import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.OneToMany;
import javax.persistence.Table;

import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

import lombok.Data;

@Data
@Entity
@Table(name="quintas")
public class Quinta {
	
	
	@Id
	@GeneratedValue(strategy=GenerationType.AUTO)
	private Long id;
	
	private String nombreQuinta;
	private String direccionCompleta;
	private String nombreProductor;
	private int superficieTotalInvernaculo;
	private int superficieTotalCampo;
	private int superficieAgroecologiaInvernaculo;
	private int superficieAgroecologiaCampo;
	private String comentarios;
	private OffsetDateTime fechaCreacion;
	private OffsetDateTime fechaActualizacion;
	private String usuarioOperacion;
	
}
