package org.iesbelen.controlador;

import java.util.List;

import org.iesbelen.modelo.Comercial;
import org.iesbelen.service.ComercialService;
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
@RequestMapping("/comerciales")
public class ComercialController {

	private final ComercialService comercialService;

	public ComercialController(ComercialService comercialService) {
		this.comercialService = comercialService;
	}

	@GetMapping({"", "/"})
	public String listar(Model model) {
		cargarLista(model);
		return "comercial";
	}

	@GetMapping("/crear")
	public String crear(Model model) {
		cargarLista(model);
		model.addAttribute("comercial", new Comercial(0, "", "", "", 0));
		return "comercial";
	}

	@PostMapping("/crear")
	public String crear(@ModelAttribute Comercial comercial) {
		comercialService.create(comercial);
		return "redirect:/comerciales/";
	}

	@GetMapping("/{id}")
	public String verDetalle(@PathVariable int id, Model model) {
		cargarLista(model);
		model.addAttribute("comercialSeleccionado", buscarComercial(id));
		return "comercial";
	}

	@GetMapping("/editar/{id}")
	public String editar(@PathVariable int id, Model model) {
		cargarLista(model);
		model.addAttribute("comercial", buscarComercial(id));
		return "comercial";
	}

	@PostMapping("/editar/{id}")
	public String editar(@PathVariable int id, @ModelAttribute Comercial comercial) {
		comercial.setId(id);
		comercialService.update(comercial);
		return "redirect:/comerciales/";
	}

	@PostMapping("/borrar/{id}")
	public String borrar(@PathVariable long id) {
		comercialService.delete(id);
		return "redirect:/comerciales/";
	}

	private void cargarLista(Model model) {
		List<Comercial> listaComerciales = comercialService.listAll();
		model.addAttribute("listaComerciales", listaComerciales);
	}

	private Comercial buscarComercial(int id) {
		return comercialService.find(id)
				.orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
	}
}
