package spg.agroecologia.tesina.runners;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import spg.agroecologia.tesina.entities.Estrategia;
import spg.agroecologia.tesina.repositories.EstrategiaRepository;

@Component
public class CreateEstrategias implements CommandLineRunner{
	
	@Autowired
	private EstrategiaRepository repository;

	@Override
	public void run(String... args) throws Exception {
//		Estrategia e1 = new Estrategia();
//		e1.setNombre("Rotaciones biodiversidad");
//		e1.setSituacionEsperable("No plantar la misma variedad. Rotar entre verduras de hoja/raíz/fruto, entre familias o variedades y "
//				+ "con diferente suceptibilidad a plagas. Rotar cada vez que se planta.");
//		
//		Estrategia e2 = new Estrategia();
//		e2.setNombre("Verduras variadas campo");
//		e2.setSituacionEsperable("Entre 4-12 surcos por variadad.");
//		
//		Estrategia e3 = new Estrategia();
//		e3.setNombre("Verduras variadas invernáculo");
//		e3.setSituacionEsperable("Una variedad por cantero o cada dos canteros una variedad.");
//		
//		Estrategia e4 = new Estrategia();
//		e4.setNombre("Combinación");
//		e4.setSituacionEsperable("Se planifica la combinación en cda surco según los cultivos disponibles."
//				+ "Se define en el momento de siembra o transplante.");
//		
//		Estrategia e5 = new Estrategia();
//		e5.setNombre("Barreras campo");
//		e5.setSituacionEsperable("Natural y/o plantada(cultivo, aromática).");
//		
//		Estrategia e6 = new Estrategia();
//		e6.setNombre("Barreras invernáculo");
//		e6.setSituacionEsperable("Plantada y/o plástico cuando sea necesario separar de lo convencional.");
//		
//		Estrategia e7 = new Estrategia();
//		e7.setNombre("Cordón/Corredor biológico campo");
//		e7.setSituacionEsperable("Al menos un espacio sin cultivar o combinado con aromática. Espacios sin cultivar o combinados"
//				+ " con aromáticas cada 10-15mts, con el ancho de surco 50cm");
//		
//		Estrategia e8 = new Estrategia();
//		e8.setNombre("Cordón/Corredor biológico invernáculo");
//		e8.setSituacionEsperable("Aromáticas y flores cada dos canteros en los postes y/o en las orillas. O islas en la hilera de cultivos de ciclo largo");
//		
//		Estrategia e9 = new Estrategia();
//		e9.setNombre("Cobertura vegetal");
//		e9.setSituacionEsperable("Que la tierra esté cubierta con algún cultivo o vegetación que sale espontánea o un mulching vegetal muerto (Paja, cama de caballo.");
//		
//		Estrategia e10 = new Estrategia();
//		e10.setNombre("Abono verde");
//		e10.setSituacionEsperable("Incorporar vegetales para nutrir la tierra: de la misma verdura, yuyos o del cultivo de cobertura. Si se siembra "
//				+ "algún cultivo no cosecharlo sino enterrarlo.");
//		
//		Estrategia e11 = new Estrategia();
//		e11.setNombre("Incorporación de otros tipo de abonos");
//		e11.setSituacionEsperable("Que se utilice al menos una de estas técnicas: bocachi, supermagro, compost, cama de pollo, abonos, líquidos enriquecidos.");
//		
//		Estrategia e12 = new Estrategia();
//		e12.setNombre("Rotaciones fortalecimiento");
//		e12.setSituacionEsperable("Intercala ciclos de cultivos +/- extractivos");
//		
//		Estrategia e13 = new Estrategia();
//		e13.setNombre("Observación directa");
//		e13.setSituacionEsperable("Observar en el suelo si hay restos de plantas (M.O) que muestre si lo cultivado se va incorporando. La tierra tiene"
//				+ " que estar suelta al moverla. ¿Raíces?");
//		
//
//		this.repository.save(e1);
//		this.repository.save(e2);
//		this.repository.save(e3);
//		this.repository.save(e4);
//		this.repository.save(e5);
//		this.repository.save(e6);
//		this.repository.save(e7);
//		this.repository.save(e8);
//		this.repository.save(e9);
//		this.repository.save(e10);
//		this.repository.save(e11);
//		this.repository.save(e12);
//		this.repository.save(e13);
		
		
		
	}

}
