package com.medifarma.medicita.controller.paciente;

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

import com.medifarma.medicita.dto.paciente.HorarioDisponibleDTO;
import com.medifarma.medicita.mapper.HorarioMapper;
import com.medifarma.medicita.model.cita.Cita;
import com.medifarma.medicita.model.medico.Horario;
import com.medifarma.medicita.repository.cita.ICitaRepository;
import com.medifarma.medicita.repository.medico.IHorarioRepository;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/paciente")
public class PacienteReprogramarController {

	@Autowired
	private ICitaRepository citaRepo;
	@Autowired
	private IHorarioRepository horarioRepo;

	@GetMapping("/reprogramar/{idCita}")
	public String mostrarReprogramacion(@PathVariable Integer idCita, Model model, HttpSession session) {
		if (session.getAttribute("usuarioLogueado") == null)
			return "redirect:/ingresar";

		Cita cita = citaRepo.findById(idCita).orElse(null);
		if (cita == null || !cita.getEstado().equals("PENDIENTE"))
			return "redirect:/paciente/dashboard";

		Integer idMedicoActual = cita.getObjHorario().getId_medico();
		List<Horario> horariosRaw = horarioRepo.findHorariosDisponiblesPorMedico(idMedicoActual);

		List<HorarioDisponibleDTO> listaDTO = horariosRaw.stream()
				.filter(h -> h.getObjMedico() != null && h.getObjMedico().getObjUsuario().getEstado().equals("A"))
				.map(HorarioMapper::toDisponibleDTOConApellido).collect(Collectors.toList());

		model.addAttribute("horarios", listaDTO);
		model.addAttribute("idCitaVieja", idCita);

		return "Sub-Pages-Paciente/reprogramarCita";
	}

	@PostMapping("/reprogramar")
	public String confirmarReprogramacion(@RequestParam("idCitaVieja") Integer idCitaVieja,
			@RequestParam("idHorarioNuevo") Integer idHorarioNuevo) {
		Cita cita = citaRepo.findById(idCitaVieja).orElse(null);
		if (cita != null && cita.getEstado().equals("PENDIENTE")) {
			cita.setId_horario(idHorarioNuevo);
			citaRepo.save(cita);
		}
		return "redirect:/paciente/dashboard";
	}
}