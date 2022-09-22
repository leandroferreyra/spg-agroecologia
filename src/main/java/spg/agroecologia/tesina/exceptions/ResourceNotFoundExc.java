package spg.agroecologia.tesina.exceptions;

public class ResourceNotFoundExc extends Exception{

	public ResourceNotFoundExc(String msj) {
		super(msj);
	}
	
	public ResourceNotFoundExc(String msj, Exception e) {
		super(msj, e);
	}
}
