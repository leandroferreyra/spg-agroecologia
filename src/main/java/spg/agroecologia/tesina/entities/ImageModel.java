package spg.agroecologia.tesina.entities;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name="imagenes")
@Data
public class ImageModel {
	
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long id;

	@Column(name="name")
	private String name;
	
	@Column(name="type")
	private String type;
	
	@Column(name="picByte")
	private byte[] picByte;
	
	@Column(name="idQuinta")
	private Long idQuinta;
	
	public ImageModel() {
		
	}
	
	
	public ImageModel(String name, String type, byte[] picByte, Long idQuinta) {
		this.name = name;
		this.type = type;
		this.picByte = picByte;
		this.idQuinta = idQuinta;
	}

	
}
