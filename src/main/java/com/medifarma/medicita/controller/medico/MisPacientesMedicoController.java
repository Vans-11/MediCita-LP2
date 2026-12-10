package com.medifarma.medicita.controller.medico;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.medifarma.medicita.dto.medico.PacienteAtendidoMedicoDTO;
import com.medifarma.medicita.model.cita.Cita;
import com.medifarma.medicita.model.medico.Medico;
import com.medifarma.medicita.model.paciente.Paciente;
import com.medifarma.medicita.model.usuario.Usuario;
import com.medifarma.medicita.repository.cita.ICitaRepository;
import com.medifarma.medicita.repository.medico.IMedicoRepository;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/medico")
public class MisPacientesMedicoController {

	@Autowired
	private IMedicoRepository repoMedico;

	@Autowired
	private ICitaRepository repoCita;

	@GetMapping("/pacientes")
	public String mostrarMisPacientes(HttpSession session, Model model) {

		Usuario usuario = (Usuario) session.getAttribute("usuarioLogueado");

		if (usuario == null || !usuario.getRol().equals("MEDICO")) {
			return "redirect:/ingresar";
		}

		Medico medico = repoMedico.buscarPorIdUsuario(usuario.getId_usuario());

		if (medico == null) {
			return "redirect:/medico/dashboard";
		}

		List<Cita> citas = repoCita.buscarPacientesAtendidosPorMedico(medico.getId_medico());

		Map<Integer, PacienteAtendidoMedicoDTO> mapa = new LinkedHashMap<>();

		for (Cita c : citas) {
			Paciente p = c.getObjPaciente();
			Integer idPaciente = p.getId_paciente();

			if (!mapa.containsKey(idPaciente)) {
				PacienteAtendidoMedicoDTO dto = new PacienteAtendidoMedicoDTO();
				dto.setIdPaciente(idPaciente);
				dto.setNombrePaciente(p.getObjUsuario().getNombre() + " " + p.getObjUsuario().getApellido());
				dto.setDni(p.getObjUsuario().getDni());
				dto.setSexo(p.getSexo());
				dto.setUltimaAtencion(c.getObjHorario().getFecha());
				dto.setTotalAtenciones(1);
				mapa.put(idPaciente, dto);
			} else {
				PacienteAtendidoMedicoDTO dto = mapa.get(idPaciente);
				dto.setTotalAtenciones(dto.getTotalAtenciones() + 1);

				LocalDate fecha = c.getObjHorario().getFecha();
				if (fecha.isAfter(dto.getUltimaAtencion())) {
					dto.setUltimaAtencion(fecha);
				}
			}
		}

		model.addAttribute("pacientes", new ArrayList<>(mapa.values()));
		model.addAttribute("nombre", usuario.getNombre());
		model.addAttribute("apellido", usuario.getApellido());
		model.addAttribute("especialidad", medico.getObjEspecialidad().getNombre());

		return "Sub-Pages-Medico/misPacientesMedico";
	}
}
