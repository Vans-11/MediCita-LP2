package com.medifarma.medicita.controller.medico;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.medifarma.medicita.dto.medico.HorarioLibreMedicoDTO;
import com.medifarma.medicita.model.medico.Horario;
import com.medifarma.medicita.model.medico.Medico;
import com.medifarma.medicita.model.usuario.Usuario;
import com.medifarma.medicita.repository.medico.IHorarioRepository;
import com.medifarma.medicita.repository.medico.IMedicoRepository;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/medico")
public class TurnosLibresMedicoController {

	@Autowired
	private IMedicoRepository repoMedico;

	@Autowired
	private IHorarioRepository repoHorario;

	@GetMapping("/turnos-libres")
	public String mostrarTurnosLibres(HttpSession session, Model model) {

		Usuario usuario = (Usuario) session.getAttribute("usuarioLogueado");

		if (usuario == null || !usuario.getRol().equals("MEDICO")) {
			return "redirect:/ingresar";
		}

		Medico medico = repoMedico.buscarPorIdUsuario(usuario.getId_usuario());

		if (medico == null) {
			return "redirect:/medico/dashboard";
		}

		List<Horario> libres = repoHorario.findHorariosDisponiblesPorMedico(medico.getId_medico());

		List<HorarioLibreMedicoDTO> turnosLibres = libres.stream().map(h -> {
			HorarioLibreMedicoDTO dto = new HorarioLibreMedicoDTO();
			dto.setIdHorario(h.getId_horario());
			dto.setFecha(h.getFecha());
			dto.setHoraInicio(h.getHora_inicio());
			dto.setHoraFin(h.getHora_fin());
			return dto;
		}).collect(Collectors.toList());

		model.addAttribute("turnosLibres",
				turnosLibres.isEmpty() ? new ArrayList<HorarioLibreMedicoDTO>() : turnosLibres);
		model.addAttribute("nombre", usuario.getNombre());
		model.addAttribute("apellido", usuario.getApellido());
		model.addAttribute("especialidad", medico.getObjEspecialidad().getNombre());

		return "Sub-Pages-Medico/turnosLibresMedico";
	}
}
