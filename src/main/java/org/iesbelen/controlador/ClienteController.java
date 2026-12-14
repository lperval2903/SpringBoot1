package org.iesbelen.controlador;

import java.util.List;

import org.iesbelen.modelo.Cliente;
import org.iesbelen.service.ClienteService;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.server.ResponseStatusException;

@Controller
//Se puede fijar ruta base de las peticiones de este controlador.
//Los mappings de los métodos tendrían este valor /clientes como
//prefijo.
@RequestMapping("/clientes")
public class ClienteController {
	
	private final ClienteService clienteService;

	public ClienteController(ClienteService clienteService) {
		this.clienteService = clienteService;
	}
	
	@GetMapping({"", "/"})
	public String listar(Model model) {
		cargarLista(model);
		return "clientes";
	}

	@GetMapping("/crear")
	public String crear(Model model) {
		cargarLista(model);
		model.addAttribute("cliente", new Cliente(0, "", "", "", "", 0));
		return "clientes";
	}

	@PostMapping("/crear")
	public String crear(@ModelAttribute Cliente cliente) {
		clienteService.create(cliente);
		return "redirect:/clientes/";
	}

	@GetMapping("/{id}")
	public String verDetalle(@PathVariable long id, Model model) {
		cargarLista(model);
		model.addAttribute("clienteSeleccionado", buscarCliente(id));
		return "clientes";
	}

	@GetMapping("/editar/{id}")
	public String editar(@PathVariable long id, Model model) {
		cargarLista(model);
		model.addAttribute("cliente", buscarCliente(id));
		return "clientes";
	}

	@PostMapping("/editar/{id}")
	public String editar(@PathVariable long id, @ModelAttribute Cliente cliente) {
		cliente.setId(id);
		clienteService.update(cliente);
		return "redirect:/clientes/";
	}

	@PostMapping("/borrar/{id}")
	public String borrar(@PathVariable long id) {
		clienteService.delete(id);
		return "redirect:/clientes/";
	}

	private void cargarLista(Model model) {
		List<Cliente> listaClientes = clienteService.listAll();
		model.addAttribute("listaClientes", listaClientes);
	}

	private Cliente buscarCliente(long id) {
		return clienteService.find(id)
				.orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
	}
}