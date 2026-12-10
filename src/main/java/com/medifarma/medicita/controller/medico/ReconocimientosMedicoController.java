package com.medifarma.medicita.controller.medico;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.medifarma.medicita.dto.medico.ReconocimientoDTO;
import com.medifarma.medicita.mapper.ReconocimientoMapper;
import com.medifarma.medicita.model.finanzas.Donacion;
import com.medifarma.medicita.model.medico.Medico;
import com.medifarma.medicita.model.usuario.Usuario;
import com.medifarma.medicita.repository.finanzas.IDonacionRepository;
import com.medifarma.medicita.repository.medico.IMedicoRepository;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/medico")
public class ReconocimientosMedicoController {

	@Autowired
	private IMedicoRepository repoMedico;

	@Autowired
	private IDonacionRepository repoDonacion;

	@GetMapping("/reconocimientos")
	public String mostrarReconocimientos(HttpSession session, Model model) {

		Usuario usuario = (Usuario) session.getAttribute("usuarioLogueado");

		if (usuario == null || !usuario.getRol().equals("MEDICO")) {
			return "redirect:/ingresar";
		}

		Medico medico = repoMedico.buscarPorIdUsuario(usuario.getId_usuario());

		if (medico == null) {
			return "redirect:/medico/dashboard";
		}

		List<Donacion> donaciones = repoDonacion.buscarDonacionesPorUsuario(usuario.getId_usuario());

		List<ReconocimientoDTO> reconocimientos = donaciones.stream().map(ReconocimientoMapper::toReconocimientoDTO)
				.collect(Collectors.toList());

		Double totalRecibido = repoDonacion.sumDonacionesPorUsuario(usuario.getId_usuario());

		model.addAttribute("reconocimientos",
				reconocimientos.isEmpty() ? new ArrayList<ReconocimientoDTO>() : reconocimientos);
		model.addAttribute("totalRecibido", String.format("%.2f", totalRecibido != null ? totalRecibido : 0.0));
		model.addAttribute("nombre", usuario.getNombre());
		model.addAttribute("apellido", usuario.getApellido());
		model.addAttribute("especialidad", medico.getObjEspecialidad().getNombre());

		return "Sub-Pages-Medico/misReconocimientos";
	}
}
