package spg.agroecologia.tesina.exceptions;

public class TokenExpiredException extends Exception{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public TokenExpiredException(String msj) {
		super(msj);
	}
	
	public TokenExpiredException(String msj, Exception e) {
		super(msj, e);
	}

}
