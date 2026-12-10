package com.medifarma.medicita.controller.medico;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import com.medifarma.medicita.dto.medico.CitaHoyMedicoDTO;
import com.medifarma.medicita.model.cita.Cita;
import com.medifarma.medicita.model.medico.Medico;
import com.medifarma.medicita.model.usuario.Usuario;
import com.medifarma.medicita.repository.cita.ICitaRepository;
import com.medifarma.medicita.repository.medico.IMedicoRepository;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/medico")
public class AgendaMedicoController {

	@Autowired
	private IMedicoRepository repoMedico;

	@Autowired
	private ICitaRepository repoCita;

	@GetMapping("/agenda")
	public String mostrarAgenda(HttpSession session, Model model) {

		Usuario usuario = (Usuario) session.getAttribute("usuarioLogueado");

		if (usuario == null || !usuario.getRol().equals("MEDICO")) {
			return "redirect:/ingresar";
		}

		Medico medico = repoMedico.buscarPorIdUsuario(usuario.getId_usuario());

		model.addAttribute("nombre", usuario.getNombre());
		model.addAttribute("apellido", usuario.getApellido());

		if (medico != null) {
			model.addAttribute("especialidad", medico.getObjEspecialidad().getNombre());

			List<Cita> citas = repoCita.buscarAgendaFinalizadasPorMedico(medico.getId_medico());

			List<CitaHoyMedicoDTO> agendaDTO = citas.stream().map(c -> {
				CitaHoyMedicoDTO dto = new CitaHoyMedicoDTO();

				dto.setIdCita(c.getId_cita());
				dto.setMotivo(c.getMotivo());
				dto.setEstado(c.getEstado());
				dto.setFecha(c.getObjHorario().getFecha());
				dto.setHoraInicio(c.getObjHorario().getHora_inicio());
				dto.setHoraFin(c.getObjHorario().getHora_fin());

				dto.setNombrePaciente(
					c.getObjPaciente().getObjUsuario().getNombre() + " " +
					c.getObjPaciente().getObjUsuario().getApellido()
				);

				return dto;
			}).collect(Collectors.toList());

			model.addAttribute("agenda", agendaDTO);
		}

		return "Sub-Pages-Medico/agendaMedico";
	}
}