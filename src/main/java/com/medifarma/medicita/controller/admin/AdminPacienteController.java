package com.medifarma.medicita.controller.admin;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.medifarma.medicita.dto.admin.PacienteAdminDTO;
import com.medifarma.medicita.mapper.PacienteMapper;
import com.medifarma.medicita.model.usuario.Usuario;
import com.medifarma.medicita.repository.paciente.IPacienteRepository;
import com.medifarma.medicita.repository.usuario.IUsuarioRepository;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/admin")
public class AdminPacienteController {

	@Autowired
	private IPacienteRepository pacienteRepo;
	@Autowired
	private IUsuarioRepository usuarioRepo;

	@GetMapping("/pacientes")
	public String listaPacientes(HttpSession session, Model model) {
		Usuario u = (Usuario) session.getAttribute("usuarioLogueado");
		if (u == null || !u.getRol().equals("ADMIN"))
			return "redirect:/ingresar";
		model.addAttribute("nombre", u.getNombre());
		model.addAttribute("apellido", u.getApellido());

		List<PacienteAdminDTO> listaDTO = pacienteRepo.findAll().stream().map(PacienteMapper::toAdminDTO)
				.collect(Collectors.toList());

		model.addAttribute("pacientes", listaDTO);
		return "Sub-Pages-Admin/Pacientes";
	}

	@PostMapping("/pacientes/toggle/{id}")
	public String togglePaciente(@PathVariable Integer id, RedirectAttributes ra, HttpSession session) {
		Usuario u = (Usuario) session.getAttribute("usuarioLogueado");
		if (u == null || !u.getRol().equals("ADMIN"))
			return "redirect:/ingresar";

		pacienteRepo.findById(id).ifPresent(p -> {
			Usuario usr = p.getObjUsuario();
			if (usr != null) {
				usr.setEstado(usr.getEstado().equals("A") ? "I" : "A");
				usuarioRepo.save(usr);
			}
		});
		ra.addFlashAttribute("msg", "Estado del paciente actualizado.");
		return "redirect:/admin/pacientes";
	}
}