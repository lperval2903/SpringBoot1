package org.iesbelen.service;

import java.util.List;
import java.util.Optional;

import org.iesbelen.dao.ComercialDAO;
import org.iesbelen.dao.PedidosDAO;
import org.iesbelen.modelo.Comercial;
import org.iesbelen.modelo.Pedido;
import org.springframework.stereotype.Service;

@Service
public class ComercialService {

	private final ComercialDAO comercialDAO;
	private final PedidosDAO pedidosDAO;

	public ComercialService(ComercialDAO comercialDAO, PedidosDAO pedidosDAO) {
		this.comercialDAO = comercialDAO;
		this.pedidosDAO = pedidosDAO;
	}

	public List<Comercial> listAll() {
		return comercialDAO.getAll();
	}

	public Optional<Comercial> find(int id) {
		return comercialDAO.find(id);
	}

	public List<Pedido> listPedidos(int idComercial) {
		return pedidosDAO.getPedidosByComercial(idComercial);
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
