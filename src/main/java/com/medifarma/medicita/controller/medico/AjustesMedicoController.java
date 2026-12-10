package com.medifarma.medicita.controller.medico;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.medifarma.medicita.dto.medico.AjustesMedicoDTO;
import com.medifarma.medicita.model.medico.Medico;
import com.medifarma.medicita.model.usuario.Usuario;
import com.medifarma.medicita.repository.medico.IEspecialidadRepository;
import com.medifarma.medicita.repository.medico.IMedicoRepository;
import com.medifarma.medicita.repository.usuario.IUsuarioRepository;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/medico")
public class AjustesMedicoController {

	@Autowired
	private IMedicoRepository repoMedico;

	@Autowired
	private IUsuarioRepository repoUsuario;

	@Autowired
	private IEspecialidadRepository repoEspecialidad;

	@GetMapping("/ajustes")
	public String mostrarAjustes(HttpSession session, Model model) {

		Usuario usuario = (Usuario) session.getAttribute("usuarioLogueado");

		if (usuario == null || !usuario.getRol().equals("MEDICO")) {
			return "redirect:/ingresar";
		}

		Medico medico = repoMedico.buscarPorIdUsuario(usuario.getId_usuario());

		if (medico == null) {
			return "redirect:/medico/dashboard";
		}

		AjustesMedicoDTO dto = new AjustesMedicoDTO();

		dto.setIdUsuario(usuario.getId_usuario());
		dto.setIdMedico(medico.getId_medico());
		dto.setNombre(usuario.getNombre());
		dto.setApellido(usuario.getApellido());
		dto.setUsername(usuario.getUsername());
		dto.setDni(usuario.getDni());
		dto.setEmail(usuario.getEmail());
		dto.setPassword(usuario.getPassword());
		dto.setRol(usuario.getRol());
		dto.setCmp(medico.getCmp());
		dto.setIdEspecialidad(medico.getObjEspecialidad().getId_especialidad());

		model.addAttribute("ajustesDTO", dto);
		model.addAttribute("especialidades", repoEspecialidad.findAll());
		model.addAttribute("nombre", usuario.getNombre());
		model.addAttribute("apellido", usuario.getApellido());
		model.addAttribute("especialidad", medico.getObjEspecialidad().getNombre());

		return "Sub-Pages-Medico/ajustesMedico";
	}

	@PostMapping("/ajustes")
	public String guardarAjustes(@ModelAttribute AjustesMedicoDTO dto, HttpSession session) {

		Usuario usuarioSesion = (Usuario) session.getAttribute("usuarioLogueado");

		if (usuarioSesion == null || !usuarioSesion.getRol().equals("MEDICO")) {
			return "redirect:/ingresar";
		}

		Usuario usuario = repoUsuario.findById(usuarioSesion.getId_usuario()).orElse(null);
		Medico medico = repoMedico.buscarPorIdUsuario(usuarioSesion.getId_usuario());

		if (usuario != null && medico != null) {

			usuario.setNombre(dto.getNombre());
			usuario.setApellido(dto.getApellido());
			usuario.setPassword(dto.getPassword());
			usuario.setUsername(dto.getUsername());

			medico.setCmp(dto.getCmp());
			medico.setId_especialidad(dto.getIdEspecialidad());

			repoUsuario.save(usuario);
			repoMedico.save(medico);

			session.setAttribute("usuarioLogueado", usuario);
		}

		return "redirect:/medico/ajustes";
	}
}
