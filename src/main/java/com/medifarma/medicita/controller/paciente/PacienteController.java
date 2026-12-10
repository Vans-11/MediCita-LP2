package com.medifarma.medicita.controller.paciente;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.medifarma.medicita.dto.paciente.MedicoFrecuenteDTO;
import com.medifarma.medicita.dto.paciente.PacienteDTO;
import com.medifarma.medicita.mapper.PacienteMapper;
import com.medifarma.medicita.model.cita.Cita;
import com.medifarma.medicita.model.paciente.Paciente;
import com.medifarma.medicita.model.usuario.Usuario;
import com.medifarma.medicita.repository.cita.ICitaRepository;
import com.medifarma.medicita.repository.paciente.IPacienteRepository;
import com.medifarma.medicita.util.FechaUtil;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/paciente")
public class PacienteController {

	@Autowired
	private IPacienteRepository repoPaciente;
	@Autowired
	private ICitaRepository repoCita;

	@GetMapping("/dashboard")
	public String mostrarDashboardPaciente(HttpSession session, Model model) {

		Usuario usuario = (Usuario) session.getAttribute("usuarioLogueado");
		if (usuario == null || !usuario.getRol().equals("PACIENTE")) {
			return "redirect:/ingresar";
		}

		Paciente p = repoPaciente.findByUsuarioIdUsuario(usuario.getId_usuario());
		boolean perfilIncompleto = false;
		PacienteDTO dto;

		if (p == null || p.getFecha_nacimiento() == null || p.getSexo() == null || p.getDireccion() == null) {
			perfilIncompleto = true;
			dto = new PacienteDTO();
			dto.setNombre(usuario.getNombre());
			dto.setApellido(usuario.getApellido());
		} else {
			dto = PacienteMapper.toPacienteDTOCompleto(usuario, p);
		}

		model.addAttribute("perfilIncompleto", perfilIncompleto);
		model.addAttribute("pacienteDTO", dto);

		List<Cita> citasRaw = repoCita.buscarCitasDirectoPorUsuarioId(usuario.getId_usuario());
		List<Cita> todasLasCitas = citasRaw.stream()
				.filter(c -> c.getObjHorario() != null && c.getObjHorario().getObjMedico() != null
						&& c.getObjHorario().getObjMedico().getObjUsuario() != null
						&& c.getObjHorario().getObjMedico().getObjUsuario().getEstado().equals("A"))
				.collect(Collectors.toList());

		Cita proxima = todasLasCitas.stream().filter(c -> c.getEstado().equals("RESERVA"))
				.min((c1, c2) -> c1.getObjHorario().getFecha().compareTo(c2.getObjHorario().getFecha())).orElse(null);

		if (proxima != null) {
			model.addAttribute("proximaCita", FechaUtil.formatearFechaCorta(proxima.getObjHorario().getFecha()));
		} else {
			model.addAttribute("proximaCita", "Ninguna");
		}

		model.addAttribute("pagosPendientes",
				todasLasCitas.stream().filter(c -> c.getEstado().equals("PENDIENTE")).count());
		model.addAttribute("citasAtendidas",
				todasLasCitas.stream().filter(c -> c.getEstado().equals("ATENDIDA")).count());
		model.addAttribute("citasReservadas",
				todasLasCitas.stream().filter(c -> c.getEstado().equals("RESERVA")).count());
		model.addAttribute("citasCanceladas",
				todasLasCitas.stream().filter(c -> c.getEstado().equals("CANCELADA")).count());
		model.addAttribute("totalCitas", todasLasCitas.size());

		List<MedicoFrecuenteDTO> medicosFrecuentes = repoCita.findTopMedicosFrecuentes(usuario.getId_usuario()).stream()
				.limit(3).map(obj -> {
					MedicoFrecuenteDTO md = new MedicoFrecuenteDTO();
					md.setNombreCompleto("Dr(a). " + obj[0] + " " + obj[1]);
					md.setEspecialidad((String) obj[2]);
					md.setIdUsuarioMedico((Integer) obj[3]);
					md.setAtenciones((Long) obj[4]);
					return md;
				}).collect(Collectors.toList());

		model.addAttribute("medicosFrecuentes", medicosFrecuentes);

		return "Sub-Pages-Paciente/principalPaciente";
	}

	@PostMapping("/actualizar-ficha")
	public String guardarFichaMedica(@ModelAttribute PacienteDTO pacienteDTO, HttpSession session) {
		Usuario usuario = (Usuario) session.getAttribute("usuarioLogueado");
		if (usuario == null)
			return "redirect:/ingresar";

		Paciente p = repoPaciente.findByUsuarioIdUsuario(usuario.getId_usuario());
		if (p == null) {
			p = new Paciente();
			p.setId_usuario(usuario.getId_usuario());
		}

		p.setFecha_nacimiento(pacienteDTO.getFechaNacimiento());
		p.setSexo(pacienteDTO.getSexo());
		p.setDireccion(pacienteDTO.getDireccion());
		repoPaciente.save(p);

		return "redirect:/paciente/dashboard";
	}
}