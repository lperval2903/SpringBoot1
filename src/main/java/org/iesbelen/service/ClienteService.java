package org.iesbelen.service;

import java.util.List;
import java.util.Optional;

import org.iesbelen.dao.ClienteDAO;
import org.iesbelen.modelo.Cliente;
import org.springframework.stereotype.Service;

@Service
public class ClienteService {
	
	private final ClienteDAO clienteDAO;
	
	//Se utiliza inyección automática por constructor del framework Spring.
	//Por tanto, se puede omitir la anotación Autowired
	//@Autowired
	public ClienteService(ClienteDAO clienteDAO) {
		this.clienteDAO = clienteDAO;
	}
	
	public List<Cliente> listAll() {
		return clienteDAO.getAll();
	}

	public Optional<Cliente> find(long id) {
		return clienteDAO.find(id);
	}

	public void create(Cliente cliente) {
		clienteDAO.create(cliente);
	}

	public void update(Cliente cliente) {
		clienteDAO.update(cliente);
	}

	public void delete(long id) {
		clienteDAO.delete(id);
	}
}
