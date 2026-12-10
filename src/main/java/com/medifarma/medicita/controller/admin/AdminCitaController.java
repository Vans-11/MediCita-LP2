package com.medifarma.medicita.controller.admin;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.medifarma.medicita.dto.admin.CitaAdminDTO;
import com.medifarma.medicita.mapper.CitaMapper;
import com.medifarma.medicita.model.usuario.Usuario;
import com.medifarma.medicita.repository.cita.ICitaRepository;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/admin")
public class AdminCitaController {

	@Autowired
	private ICitaRepository citaRepo;

	@GetMapping("/citas")
	public String listaCitas(HttpSession session, Model model) {
		Usuario u = (Usuario) session.getAttribute("usuarioLogueado");
		if (u == null || !u.getRol().equals("ADMIN"))
			return "redirect:/ingresar";
		model.addAttribute("nombre", u.getNombre());
		model.addAttribute("apellido", u.getApellido());

		List<CitaAdminDTO> listaDTO = citaRepo.findAll().stream().map(CitaMapper::toAdminDTO)
				.collect(Collectors.toList());

		model.addAttribute("citas", listaDTO);
		return "Sub-Pages-Admin/Citas";
	}
}