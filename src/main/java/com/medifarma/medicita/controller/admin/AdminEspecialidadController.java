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
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.medifarma.medicita.dto.admin.EspecialidadAdminDTO;
import com.medifarma.medicita.mapper.EspecialidadMapper;
import com.medifarma.medicita.model.medico.Especialidad;
import com.medifarma.medicita.model.usuario.Usuario;
import com.medifarma.medicita.repository.medico.IEspecialidadRepository;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/admin")
public class AdminEspecialidadController {

	@Autowired
	private IEspecialidadRepository especialidadRepo;

	@GetMapping("/especialidades")
	public String listaEspecialidades(HttpSession session, Model model) {
		Usuario u = (Usuario) session.getAttribute("usuarioLogueado");
		if (u == null || !u.getRol().equals("ADMIN"))
			return "redirect:/ingresar";
		model.addAttribute("nombre", u.getNombre());
		model.addAttribute("apellido", u.getApellido());

		List<EspecialidadAdminDTO> listaDTO = especialidadRepo.findAll().stream().map(EspecialidadMapper::toAdminDTO)
				.collect(Collectors.toList());

		model.addAttribute("especialidades", listaDTO);
		return "Sub-Pages-Admin/Especialidades";
	}

	@PostMapping("/especialidades/registrar")
	public String registrarEspecialidad(@RequestParam String nombre, RedirectAttributes ra, HttpSession session) {
		Usuario u = (Usuario) session.getAttribute("usuarioLogueado");
		if (u == null || !u.getRol().equals("ADMIN"))
			return "redirect:/ingresar";

		String nombreLimpiado = nombre.trim();

		if (especialidadRepo.existsByNombre(nombreLimpiado)) {
			ra.addFlashAttribute("error", "Error: La especialidad '" + nombreLimpiado + "' ya existe en el sistema.");
			return "redirect:/admin/especialidades";
		}

		Especialidad esp = new Especialidad();
		esp.setNombre(nombreLimpiado);
		esp.setEstado("A");
		especialidadRepo.save(esp);
		ra.addFlashAttribute("msg", "Especialidad registrada correctamente.");
		return "redirect:/admin/especialidades";
	}

	@PostMapping("/especialidades/toggle/{id}")
	public String toggleEspecialidad(@PathVariable Integer id, RedirectAttributes ra, HttpSession session) {
		Usuario u = (Usuario) session.getAttribute("usuarioLogueado");
		if (u == null || !u.getRol().equals("ADMIN"))
			return "redirect:/ingresar";

		especialidadRepo.findById(id).ifPresent(e -> {
			e.setEstado(e.getEstado().equals("A") ? "I" : "A");
			especialidadRepo.save(e);
		});
		ra.addFlashAttribute("msg", "Estado de especialidad actualizado.");
		return "redirect:/admin/especialidades";
	}
}