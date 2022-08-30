package spg.agroecologia.tesina.exceptions;

public class ConflictEmailExc extends Exception {
	
	public ConflictEmailExc(String msj) {
		super(msj);
	}
	
	public ConflictEmailExc(String msj, Exception e) {
		super(msj, e);
	}

}
