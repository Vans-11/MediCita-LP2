package com.medifarma.medicita.controller.medico;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.medifarma.medicita.dto.medico.AtencionMedicaDTO;
import com.medifarma.medicita.dto.medico.ExpedienteEntradaDTO;
import com.medifarma.medicita.dto.medico.RecetaFrecuenteDTO;
import com.medifarma.medicita.dto.medico.RecetaMedicaDTO;
import com.medifarma.medicita.mapper.ExpedienteMapper;
import com.medifarma.medicita.model.cita.Cita;
import com.medifarma.medicita.model.medico.Medico;
import com.medifarma.medicita.model.paciente.Historial;
import com.medifarma.medicita.model.cita.Receta;
import com.medifarma.medicita.model.usuario.Usuario;
import com.medifarma.medicita.repository.cita.ICitaRepository;
import com.medifarma.medicita.repository.medico.IMedicoRepository;
import com.medifarma.medicita.repository.paciente.IHistorialRepository;
import com.medifarma.medicita.repository.cita.IRecetaRepository;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/medico")
public class AtencionMedicaController {

	@Autowired
	private ICitaRepository repoCita;

	@Autowired
	private IHistorialRepository repoHistorial;

	@Autowired
	private IRecetaRepository repoReceta;

	@Autowired
	private IMedicoRepository repoMedico;

	@GetMapping("/atender-paciente/{idCita}")
	public String mostrarAtencion(@PathVariable Integer idCita, HttpSession session, Model model) {

		Usuario usuario = (Usuario) session.getAttribute("usuarioLogueado");

		if (usuario == null || !usuario.getRol().equals("MEDICO")) {
			return "redirect:/ingresar";
		}

		Cita cita = repoCita.findById(idCita).orElse(null);

		if (cita == null) {
			return "redirect:/medico/citas-hoy";
		}

		AtencionMedicaDTO dto = new AtencionMedicaDTO();
		dto.setIdCita(idCita);

		dto.getRecetas().add(new RecetaMedicaDTO());

		model.addAttribute("atencionDTO", dto);
		model.addAttribute("cita", cita);
		model.addAttribute("nombre", usuario.getNombre());
		model.addAttribute("apellido", usuario.getApellido());

		// Funcionalidad 1: Expediente Clínico Global — historial completo
		// del paciente (de cualquier médico), para que el doctor que atiende
		// hoy vea qué le recetaron otros doctores antes.
		if (cita.getObjPaciente() != null) {
			Integer idPaciente = cita.getObjPaciente().getId_paciente();
			List<Historial> historialesPrevios = repoHistorial.buscarTodoElHistorialPorPaciente(idPaciente);

			List<ExpedienteEntradaDTO> expediente = historialesPrevios.stream().map(h -> {
				List<Receta> recetas = repoReceta.buscarPorIdHistorial(h.getId_historial());
				return ExpedienteMapper.toExpedienteEntradaDTO(h, recetas);
			}).collect(Collectors.toList());

			model.addAttribute("expedienteClinico", expediente);
		} else {
			model.addAttribute("expedienteClinico", new ArrayList<>());
		}

		// Funcionalidad 2: Recetas más frecuentes de este médico, para
		// autocompletar el formulario con un clic.
		Medico medico = repoMedico.buscarPorIdUsuario(usuario.getId_usuario());
		if (medico != null) {
			List<Object[]> filas = repoReceta.recetasMasFrecuentesPorMedico(medico.getId_medico());

			List<RecetaFrecuenteDTO> recetasFrecuentes = filas.stream().map(f -> {
				RecetaFrecuenteDTO r = new RecetaFrecuenteDTO();
				r.setMedicamento((String) f[0]);
				r.setDosis((String) f[1]);
				r.setFrecuencia((String) f[2]);
				r.setDuracion((String) f[3]);
				r.setVecesUsada((Long) f[4]);
				return r;
			}).collect(Collectors.toList());

			model.addAttribute("recetasFrecuentes", recetasFrecuentes);
		} else {
			model.addAttribute("recetasFrecuentes", new ArrayList<>());
		}

		return "Sub-Pages-Medico/atenderPaciente";
	}

	@PostMapping("/confirmar-atencion")
	public String confirmarAtencion(@ModelAttribute AtencionMedicaDTO dto, HttpSession session) {

		Usuario usuario = (Usuario) session.getAttribute("usuarioLogueado");

		if (usuario == null || !usuario.getRol().equals("MEDICO")) {
			return "redirect:/ingresar";
		}

		Cita cita = repoCita.findById(dto.getIdCita()).orElse(null);

		if (cita != null) {
			Historial historial = new Historial();
			historial.setId_cita(cita.getId_cita());
			historial.setObjCita(cita);
			historial.setDiagnostico(dto.getDiagnostico());
			historial.setTratamiento(dto.getTratamiento());
			historial.setObservaciones(dto.getObservaciones());

			repoHistorial.save(historial);

			for (RecetaMedicaDTO r : dto.getRecetas()) {
				if (r.getMedicamento() != null && !r.getMedicamento().isBlank()) {
					Receta receta = new Receta();
					receta.setId_historial(historial.getId_historial());
					receta.setObjHistorial(historial);
					receta.setMedicamento(r.getMedicamento());
					receta.setDosis(r.getDosis());
					receta.setFrecuencia(r.getFrecuencia());
					receta.setDuracion(r.getDuracion());

					repoReceta.save(receta);
				}
			}

			cita.setEstado("ATENDIDA");
			repoCita.save(cita);
		}

		return "redirect:/medico/citas-hoy";
	}

	@PostMapping("/cancelar-atencion")
	public String cancelarAtencion(@RequestParam("idCita") Integer idCita, HttpSession session) {

		Usuario usuario = (Usuario) session.getAttribute("usuarioLogueado");

		if (usuario == null || !usuario.getRol().equals("MEDICO")) {
			return "redirect:/ingresar";
		}

		Cita cita = repoCita.findById(idCita).orElse(null);

		if (cita != null) {
			cita.setEstado("CANCELADA");
			repoCita.save(cita);
		}

		return "redirect:/medico/citas-hoy";
	}

	@PostMapping("/marcar-ausente-atencion")
	public String marcarAusenteDesdeAtencion(@RequestParam("idCita") Integer idCita, HttpSession session) {

		Usuario usuario = (Usuario) session.getAttribute("usuarioLogueado");

		if (usuario == null || !usuario.getRol().equals("MEDICO")) {
			return "redirect:/ingresar";
		}

		Cita cita = repoCita.findById(idCita).orElse(null);

		if (cita != null) {
			cita.setEstado("AUSENTE");
			repoCita.save(cita);
		}

		return "redirect:/medico/citas-hoy";
	}
}