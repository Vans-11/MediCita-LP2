package com.medifarma.medicita.controller.auth;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.medifarma.medicita.model.usuario.Usuario;
import com.medifarma.medicita.repository.usuario.IUsuarioRepository;
import com.medifarma.medicita.service.LoginService;

import jakarta.servlet.http.HttpSession;

@Controller
public class LoginController {

	@Autowired
	private LoginService loginService;

	@Autowired
	private IUsuarioRepository repoUsuario;

	@GetMapping("/ingresar")
	public String mostrarFormulario(Model model) {
		model.addAttribute("usuario", new Usuario());
		return "login";
	}

	@PostMapping("/ingresar")
	public String procesarLogin(@ModelAttribute Usuario usuario, Model model, HttpSession session) {

		Usuario u = loginService.validarUsuario(usuario.getUsername(), usuario.getPassword());

		if (u == null || !u.getPassword().equals(usuario.getPassword())) {
			model.addAttribute("mensaje", "Usuario o contraseña incorrectos");
			model.addAttribute("cssmensaje", "alert alert-danger");
			return "login";
		}

		session.setAttribute("usuarioLogueado", u);

		return switch (u.getRol()) {
		case "PACIENTE" -> "redirect:/paciente/dashboard";
		case "MEDICO" -> "redirect:/medico/dashboard";
		case "ADMIN" -> "redirect:/admin/dashboard";
		default -> "redirect:/ingresar";
		};
	}

	@PostMapping("/logout")
	public String cerrarSesion(HttpSession session) {
		session.invalidate();
		return "redirect:/ingresar";
	}

}