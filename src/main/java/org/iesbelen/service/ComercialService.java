package org.iesbelen.service;

import java.util.List;
import java.util.Optional;

import org.iesbelen.dao.ComercialDAO;
import org.iesbelen.modelo.Comercial;
import org.springframework.stereotype.Service;

@Service
public class ComercialService {

	private final ComercialDAO comercialDAO;

	public ComercialService(ComercialDAO comercialDAO) {
		this.comercialDAO = comercialDAO;
	}

	public List<Comercial> listAll() {
		return comercialDAO.getAll();
	}

	public Optional<Comercial> find(int id) {
		return comercialDAO.find(id);
	}

	public void create(Comercial comercial) {
		comercialDAO.create(comercial);
	}

	public void update(Comercial comercial) {
		comercialDAO.update(comercial);
	}

	public void delete(long id) {
		comercialDAO.delete(id);
	}
}
