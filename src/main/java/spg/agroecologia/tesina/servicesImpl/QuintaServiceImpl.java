package spg.agroecologia.tesina.servicesImpl;

import java.time.OffsetDateTime;
import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import spg.agroecologia.tesina.dtos.requests.QuintaDTO;
import spg.agroecologia.tesina.dtos.responses.QuintaResponse;
import spg.agroecologia.tesina.entities.Quinta;
import spg.agroecologia.tesina.exceptions.ResourceNotFoundExc;
import spg.agroecologia.tesina.mappers.QuintaDTOToQuinta;
import spg.agroecologia.tesina.repositories.QuintaRepository;
import spg.agroecologia.tesina.services.QuintaService;

@Service
@Transactional
public class QuintaServiceImpl implements QuintaService{
	
	@Autowired
	private QuintaRepository quintaRepository;
	
	@Autowired
	private QuintaDTOToQuinta quintaMapper;

	@Transactional(readOnly = true)
	@Override
	public List<QuintaResponse> getAllQuintas() {
		List<Quinta> quintas = (List<Quinta>) this.quintaRepository.findAll();
		return quintas.stream().map(quinta -> QuintaResponse.builder()
				.id(quinta.getId())
				.nombreQuinta(quinta.getNombreQuinta())
				.nombreProductor(quinta.getNombreProductor())
				.direccion(quinta.getDireccion())
				.superficieTotalCampo(quinta.getSuperficieTotalCampo())
				.superficieTotalInvernaculo(quinta.getSuperficieTotalInvernaculo())
				.superficieAgroecologiaCampo(quinta.getSuperficieAgroecologiaCampo())
				.superficieAgroecologiaInvernaculo(quinta.getSuperficieAgroecologiaInvernaculo())
				.comentarios(quinta.getComentarios())
				.build())
				.collect(Collectors.toList());
	}

	@Transactional(readOnly = true)
	@Override
	@CachePut(cacheNames = "quintas", key="#id")
	public Quinta getQuinta(Long id) throws ResourceNotFoundExc {
		Optional<Quinta> quintaOpt = this.quintaRepository.findById(id);
		if (!quintaOpt.isPresent()) {
			throw new ResourceNotFoundExc("No se encuentra la quinta con id " + id);
		}
		return quintaOpt.get();
	}

	@Transactional
	@Override
	@CachePut(cacheNames = "quintas")
	public QuintaResponse saveQuinta(QuintaDTO quintaDTO) {
		Quinta quinta = this.quintaRepository.save(this.quintaMapper.map(quintaDTO));
		return QuintaResponse.builder()
				.id(quinta.getId())
				.nombreQuinta(quinta.getNombreQuinta())
				.nombreProductor(quinta.getNombreProductor())
				.direccion(quinta.getDireccion())
				.superficieTotalCampo(quinta.getSuperficieTotalCampo())
				.superficieTotalInvernaculo(quinta.getSuperficieTotalInvernaculo())
				.superficieAgroecologiaCampo(quinta.getSuperficieAgroecologiaCampo())
				.superficieAgroecologiaInvernaculo(quinta.getSuperficieAgroecologiaInvernaculo())
				.comentarios(quinta.getComentarios())
				.usuarioOperacion(quinta.getUsuarioOperacion())
				.build();
	}

	@Transactional
	@Override
	@CacheEvict(cacheNames = "quintas", key = "#id")
	public void deleteQuintaByID(Long id) throws ResourceNotFoundExc {
		Optional<Quinta> quintaOpt = this.quintaRepository.findById(id);
		if (!quintaOpt.isPresent()) {
			throw new ResourceNotFoundExc("No se encuentra la quinta con id " + id);
		}
		this.quintaRepository.deleteById(id);
	}

	@Transactional(readOnly = true)
	@Override
	public boolean existsQuintaByID(Long id) {
		return this.quintaRepository.existsById(id);
	}

	@Transactional
	@Override
	@CachePut(cacheNames = "quintas", key = "#quinta.id")
	public void updateQuintaByID(Quinta quinta) {
		quinta.setFechaActualizacion(OffsetDateTime.now());
		this.quintaRepository.save(quinta);
	}

	@Transactional
	@Override
	@CachePut(cacheNames = "quintas", key = "#quinta.id")
	public void updateQuinta(Quinta quinta, QuintaDTO quintaDTO) {
		quinta.setFechaActualizacion(OffsetDateTime.now());
		quinta.setUsuarioOperacion(quintaDTO.getUsuarioOperacion());
		quinta.setNombreQuinta(quintaDTO.getNombreQuinta());
		quinta.setNombreProductor(quintaDTO.getNombreProductor());
		quinta.setDireccion(quintaDTO.getDireccion());
		quinta.setComentarios(quintaDTO.getComentarios());
		quinta.setSuperficieTotalCampo(quintaDTO.getSuperficieTotalCampo());
		quinta.setSuperficieTotalInvernaculo(quintaDTO.getSuperficieTotalInvernaculo());
		quinta.setSuperficieAgroecologiaCampo(quintaDTO.getSuperficieAgroecologiaCampo());
		quinta.setSuperficieAgroecologiaInvernaculo(quintaDTO.getSuperficieAgroecologiaInvernaculo());
		this.quintaRepository.save(quinta);
	}

}
