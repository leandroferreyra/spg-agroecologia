package spg.agroecologia.tesina.mappers;

import spg.agroecologia.tesina.exceptions.ResourceNotFoundExc;

public interface IMapper<I,O>  {
	
	public O map(I in) throws ResourceNotFoundExc;

}
