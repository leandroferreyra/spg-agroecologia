package spg.agroecologia.tesina.servicesImpl;

import java.io.IOException;
import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.Arrays;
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
import org.springframework.web.multipart.MultipartFile;

import spg.agroecologia.tesina.dtos.requests.QuintaDTO;
import spg.agroecologia.tesina.dtos.responses.QuintaResponse;
import spg.agroecologia.tesina.dtos.responses.VisitaResponse;
import spg.agroecologia.tesina.entities.ImagenQuinta;
import spg.agroecologia.tesina.entities.Quinta;
import spg.agroecologia.tesina.exceptions.ResourceNotFoundExc;
import spg.agroecologia.tesina.mappers.QuintaDTOToQuinta;
import spg.agroecologia.tesina.mappers.QuintaResponseToQuinta;
import spg.agroecologia.tesina.mappers.QuintaToQuintaResponse;
import spg.agroecologia.tesina.repositories.QuintaRepository;
import spg.agroecologia.tesina.services.QuintaService;
import spg.agroecologia.tesina.services.VisitaService;

@Service
@Transactional
public class QuintaServiceImpl implements QuintaService {

	@Autowired
	private QuintaRepository quintaRepository;

	@Autowired
	private QuintaDTOToQuinta quintaMapper;

	@Autowired
	private QuintaResponseToQuinta responseToEntity;

	@Autowired
	private QuintaToQuintaResponse mapQuintaToResponse;

	@Autowired
	private VisitaService visitaService;

	@Transactional(readOnly = true)
	@Override
	public List<QuintaResponse> getAllQuintas() {
		List<Quinta> quintas = (List<Quinta>) this.quintaRepository.findAll();
		return quintas.stream().map(quinta -> this.mapQuintaToResponse.map(quinta)).collect(Collectors.toList());
	}

	@Transactional(readOnly = true)
	@Override
	@CachePut(cacheNames = "quintas", key = "#id")
	public QuintaResponse getQuinta(Long id) throws ResourceNotFoundExc {
		Optional<Quinta> quintaOpt = this.quintaRepository.findById(id);
		if (!quintaOpt.isPresent()) {
			throw new ResourceNotFoundExc("No se encuentra la quinta con id " + id);
		}
		return this.mapQuintaToResponse.map(quintaOpt.get());
	}

	@Transactional
	@Override
	@CachePut(cacheNames = "quintas")
	public QuintaResponse saveQuinta(QuintaDTO quintaDTO, List<MultipartFile> files) throws IOException {
		Quinta quinta = this.quintaMapper.map(quintaDTO);
		List<ImagenQuinta> imagenes = new ArrayList<>();
		if (files != null) {
			files.stream().forEach(file -> {
				ImagenQuinta imagen = new ImagenQuinta();
				try {
					imagen.setNombre(file.getName());
					imagen.setType(file.getContentType());
					imagen.setQuinta(quinta);
					imagen.setSize(file.getSize());
					imagen.setContenido(file.getBytes());
				} catch (IOException e) {
					e.printStackTrace();
				}
				imagenes.add(imagen);
			});
		}
		quinta.setImagenes(imagenes);
		Quinta quintaGuardada = this.quintaRepository.save(quinta);
		return this.mapQuintaToResponse.map(quintaGuardada);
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

//	@Transactional
//	@Override
//	@CachePut(cacheNames = "quintas", key = "#quinta.id")
//	public void updateQuintaByID(Quinta quinta) {
//		quinta.setFechaActualizacion(OffsetDateTime.now());
//		this.quintaRepository.save(quinta);
//	}

	@Transactional
	@Override
	public QuintaResponse updateQuinta(QuintaResponse quintaResponse, QuintaDTO quintaDTO, List<MultipartFile> files) throws ResourceNotFoundExc {
		quintaResponse.setNombreQuinta(quintaDTO.getNombreQuinta());
		quintaResponse.setNombreProductor(quintaDTO.getNombreProductor());
		quintaResponse.setDireccion(quintaDTO.getDireccion());
		quintaResponse.setComentarios(quintaDTO.getComentarios());
		quintaResponse.setSuperficieTotalCampo(quintaDTO.getSuperficieTotalCampo());
		quintaResponse.setSuperficieTotalInvernaculo(quintaDTO.getSuperficieTotalInvernaculo());
		quintaResponse.setSuperficieAgroecologiaCampo(quintaDTO.getSuperficieAgroecologiaCampo());
		quintaResponse.setSuperficieAgroecologiaInvernaculo(quintaDTO.getSuperficieAgroecologiaInvernaculo());
		Quinta quinta = this.responseToEntity.map(quintaResponse);
		quinta.setFechaActualizacion(OffsetDateTime.now());
		
		List<ImagenQuinta> imagenes = new ArrayList<>();
		if (files != null) {
			files.stream().forEach(file -> {
				ImagenQuinta imagen = new ImagenQuinta();
				try {
					imagen.setNombre(file.getName());
					imagen.setType(file.getContentType());
					imagen.setQuinta(quinta);
					imagen.setSize(file.getSize());
					imagen.setContenido(file.getBytes());
				} catch (IOException e) {
					e.printStackTrace();
				}
				imagenes.add(imagen);
			});
		}
		quinta.setImagenes(imagenes);
		Quinta quintaGuardada = this.quintaRepository.save(quinta);
		return this.mapQuintaToResponse.map(quintaGuardada);
	}

}
