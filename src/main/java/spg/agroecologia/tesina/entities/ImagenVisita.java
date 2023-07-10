package spg.agroecologia.tesina.entities;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Lob;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name="imagen_visita")
@Data
public class ImagenVisita {
	
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long id;
	
    @ManyToOne(fetch = FetchType.LAZY)
    private Visita visita;

	@Column(name="nombre")
	private String nombre;
	
	@Column(name="type")
	private String type;
	
	@Column(name="size")
	private Long size;
	
	@Lob
	@Column(name="contenido")
	private byte[] contenido;
	
	
}
