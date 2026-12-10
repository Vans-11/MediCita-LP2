package com.medifarma.medicita.controller.auth;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.medifarma.medicita.model.usuario.Usuario;
import com.medifarma.medicita.repository.usuario.IUsuarioRepository;
import com.medifarma.medicita.service.UsuarioService;

@Controller
public class RegistrarController {

	@Autowired
	private UsuarioService usuarioService;

	@Autowired
	private IUsuarioRepository repoUsua;

	@GetMapping("/crear-cuenta")
	public String mostrarFormularioRegistro(Model model) {
		model.addAttribute("usuario", new Usuario());
		return "registrar";
	}

	@PostMapping("/crear-cuenta")
	public String grabarUsuario(@ModelAttribute Usuario usuario, Model model, RedirectAttributes redirectAttributes) {
		try {

			usuario.setRol("PACIENTE");
			usuario.setEstado("A");

			usuarioService.registrarUsuario(usuario);

			redirectAttributes.addFlashAttribute("mensaje", "¡Registro exitoso!");
			redirectAttributes.addFlashAttribute("cssmensaje", "alert alert-success");

			return "redirect:/ingresar";

		} catch (Exception e) {
			e.printStackTrace();
			model.addAttribute("mensaje", "Error al registrar: " + e.getMessage());
			model.addAttribute("cssmensaje", "alert alert-danger");
			return "registrar";
		}
	}
}
