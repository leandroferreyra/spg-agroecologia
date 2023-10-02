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

import lombok.Data;

@Entity
@Table(name="imagen_home")
@Data
public class ImagenHome {
	
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long id;
	
    @ManyToOne(fetch = FetchType.LAZY)
    private Home home;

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
