package com.medifarma.medicita.controller.paciente;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.medifarma.medicita.dto.paciente.HorarioDisponibleDTO;
import com.medifarma.medicita.mapper.HorarioMapper;
import com.medifarma.medicita.model.cita.Cita;
import com.medifarma.medicita.model.medico.Horario;
import com.medifarma.medicita.model.paciente.Paciente;
import com.medifarma.medicita.model.usuario.Usuario;
import com.medifarma.medicita.repository.cita.ICitaRepository;
import com.medifarma.medicita.repository.medico.IHorarioRepository;
import com.medifarma.medicita.repository.paciente.IPacienteRepository;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/paciente")
public class ReservarCitaController {

	@Autowired
	private IHorarioRepository repoHorario;
	@Autowired
	private ICitaRepository repoCita;
	@Autowired
	private IPacienteRepository repoPaciente;

	@GetMapping("/reservar")
	public String mostrarFormularioReserva(Model model, HttpSession session) {
		Usuario usuario = (Usuario) session.getAttribute("usuarioLogueado");
		if (usuario == null)
			return "redirect:/ingresar";

		List<Horario> horariosRaw = repoHorario.findHorariosDisponibles();

		List<Horario> horariosFiltrados = horariosRaw.stream().filter(h -> h.getObjMedico() != null
				&& h.getObjMedico().getObjUsuario() != null && h.getObjMedico().getObjUsuario().getEstado().equals("A"))
				.collect(Collectors.toList());

		List<HorarioDisponibleDTO> listaDTO = horariosFiltrados.stream().map(HorarioMapper::toDisponibleDTOConNombre)
				.collect(Collectors.toList());

		model.addAttribute("horarios", listaDTO);
		return "Sub-Pages-Paciente/reservarCita";
	}

	@PostMapping("/reservar")
	public String confirmarReserva(@RequestParam("idHorario") Integer idHorario, @RequestParam("motivo") String motivo,
			HttpSession session) {

		Usuario usuario = (Usuario) session.getAttribute("usuarioLogueado");
		if (usuario == null)
			return "redirect:/ingresar";

		Paciente paciente = repoPaciente.findByUsuarioIdUsuario(usuario.getId_usuario());

		if (paciente == null) {
			return "redirect:/paciente/dashboard";
		}

		Horario horario = repoHorario.findById(idHorario).orElse(null);
		if (horario != null) {
			Cita nuevaCita = new Cita();
			nuevaCita.setObjPaciente(paciente);
			nuevaCita.setId_paciente(paciente.getId_paciente());
			nuevaCita.setObjHorario(horario);
			nuevaCita.setId_horario(horario.getId_horario());
			nuevaCita.setMotivo(motivo);
			nuevaCita.setEstado("PENDIENTE");
			nuevaCita.setFecha_registro(LocalDateTime.now());
			repoCita.save(nuevaCita);
		}

		return "redirect:/paciente/dashboard";
	}
}