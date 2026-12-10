package com.medifarma.medicita.controller.admin;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.medifarma.medicita.dto.admin.DonacionAdminDTO;
import com.medifarma.medicita.mapper.DonacionMapper;
import com.medifarma.medicita.model.usuario.Usuario;
import com.medifarma.medicita.repository.finanzas.IDonacionRepository;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/admin")
public class AdminDonacionController {

	@Autowired
	private IDonacionRepository donacionRepo;

	@GetMapping("/donaciones")
	public String listaDonaciones(HttpSession session, Model model) {
		Usuario u = (Usuario) session.getAttribute("usuarioLogueado");
		if (u == null || !u.getRol().equals("ADMIN"))
			return "redirect:/ingresar";
		model.addAttribute("nombre", u.getNombre());
		model.addAttribute("apellido", u.getApellido());

		List<DonacionAdminDTO> listaDTO = donacionRepo.findAll().stream().map(DonacionMapper::toAdminDTO)
				.collect(Collectors.toList());

		model.addAttribute("donaciones", listaDTO);
		model.addAttribute("totalDonado", String.format("%.2f", donacionRepo.sumDonacionesTotales()));
		return "Sub-Pages-Admin/Donaciones";
	}
}