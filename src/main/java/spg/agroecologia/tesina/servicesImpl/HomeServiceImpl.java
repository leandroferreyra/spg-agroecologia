package spg.agroecologia.tesina.servicesImpl;

import java.util.List;

import javax.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import spg.agroecologia.tesina.dtos.requests.HomeDTO;
import spg.agroecologia.tesina.entities.Home;
import spg.agroecologia.tesina.repositories.HomeRepository;
import spg.agroecologia.tesina.services.HomeService;

@Service
@Transactional
public class HomeServiceImpl implements HomeService {
	
	@Autowired
	private HomeRepository homeRepository;

	@Override
	public Home getHome() {
		List<Home> list = (List<Home>) this.homeRepository.findAll();
		if (!list.isEmpty()) {
			return list.get(0);
		}
		return null;
	}

	@Override
	public Home saveHome(HomeDTO home) {
		Home homeEntity = new Home();
		homeEntity.setInfo(home.getInfo());
		return this.homeRepository.save(homeEntity);
	}

}
