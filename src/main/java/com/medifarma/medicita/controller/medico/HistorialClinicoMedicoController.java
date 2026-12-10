package com.medifarma.medicita.controller.medico;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.medifarma.medicita.dto.medico.HistorialDetalleMedicoDTO;
import com.medifarma.medicita.dto.medico.HistorialPacienteMedicoDTO;
import com.medifarma.medicita.dto.medico.RecetaDetalleDTO;
import com.medifarma.medicita.model.cita.Receta;
import com.medifarma.medicita.model.medico.Medico;
import com.medifarma.medicita.model.paciente.Historial;
import com.medifarma.medicita.model.paciente.Paciente;
import com.medifarma.medicita.model.usuario.Usuario;
import com.medifarma.medicita.repository.cita.IRecetaRepository;
import com.medifarma.medicita.repository.medico.IMedicoRepository;
import com.medifarma.medicita.repository.paciente.IHistorialRepository;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/medico")
public class HistorialClinicoMedicoController {

	@Autowired
	private IMedicoRepository repoMedico;

	@Autowired
	private IHistorialRepository repoHistorial;

	@Autowired
	private IRecetaRepository repoReceta;

	@GetMapping("/historiales")
	public String mostrarPacientesAtendidos(HttpSession session, Model model) {

		Usuario usuario = (Usuario) session.getAttribute("usuarioLogueado");

		if (usuario == null || !usuario.getRol().equals("MEDICO")) {
			return "redirect:/ingresar";
		}

		Medico medico = repoMedico.buscarPorIdUsuario(usuario.getId_usuario());

		if (medico == null) {
			return "redirect:/medico/dashboard";
		}

		List<Historial> historiales = repoHistorial.buscarHistorialesPorMedico(medico.getId_medico());

		Map<Integer, HistorialPacienteMedicoDTO> mapa = new LinkedHashMap<>();

		for (Historial h : historiales) {
			Paciente p = h.getObjCita().getObjPaciente();
			Integer idPaciente = p.getId_paciente();

			if (!mapa.containsKey(idPaciente)) {
				HistorialPacienteMedicoDTO dto = new HistorialPacienteMedicoDTO();
				dto.setIdPaciente(idPaciente);
				dto.setNombrePaciente(p.getObjUsuario().getNombre() + " " + p.getObjUsuario().getApellido());
				dto.setCantidadAtenciones(1);
				mapa.put(idPaciente, dto);
			} else {
				HistorialPacienteMedicoDTO dto = mapa.get(idPaciente);
				dto.setCantidadAtenciones(dto.getCantidadAtenciones() + 1);
			}
		}

		model.addAttribute("pacientesHistorial", new ArrayList<>(mapa.values()));
		model.addAttribute("nombre", usuario.getNombre());
		model.addAttribute("apellido", usuario.getApellido());
		model.addAttribute("especialidad", medico.getObjEspecialidad().getNombre());

		return "Sub-Pages-Medico/historialesMedico";
	}

	@GetMapping("/historiales/paciente/{idPaciente}")
	public String mostrarAtencionesPaciente(@PathVariable Integer idPaciente, HttpSession session, Model model) {

		Usuario usuario = (Usuario) session.getAttribute("usuarioLogueado");

		if (usuario == null || !usuario.getRol().equals("MEDICO")) {
			return "redirect:/ingresar";
		}

		Medico medico = repoMedico.buscarPorIdUsuario(usuario.getId_usuario());

		List<Historial> atenciones = repoHistorial.buscarHistorialesPorMedicoYPaciente(medico.getId_medico(),
				idPaciente);

		model.addAttribute("atenciones", atenciones);
		model.addAttribute("nombre", usuario.getNombre());
		model.addAttribute("apellido", usuario.getApellido());
		model.addAttribute("especialidad", medico.getObjEspecialidad().getNombre());

		return "Sub-Pages-Medico/atencionesPacienteMedico";
	}

	@GetMapping("/historiales/detalle/{idHistorial}")
	public String detalleHistorial(@PathVariable Integer idHistorial, HttpSession session, Model model) {

		Usuario usuario = (Usuario) session.getAttribute("usuarioLogueado");

		if (usuario == null || !usuario.getRol().equals("MEDICO")) {
			return "redirect:/ingresar";
		}

		Historial historial = repoHistorial.findById(idHistorial).orElse(null);

		if (historial == null) {
			return "redirect:/medico/historiales";
		}

		HistorialDetalleMedicoDTO dto = new HistorialDetalleMedicoDTO();
		dto.setIdHistorial(historial.getId_historial());
		dto.setDiagnostico(historial.getDiagnostico());
		dto.setTratamiento(historial.getTratamiento());
		dto.setObservaciones(historial.getObservaciones());

		List<Receta> recetas = repoReceta.buscarPorIdHistorial(idHistorial);

		for (Receta r : recetas) {
			RecetaDetalleDTO rd = new RecetaDetalleDTO();
			rd.setIdReceta(r.getId_receta());
			rd.setMedicamento(r.getMedicamento());
			rd.setDosis(r.getDosis());
			rd.setFrecuencia(r.getFrecuencia());
			rd.setDuracion(r.getDuracion());
			dto.getRecetas().add(rd);
		}

		Medico medico = repoMedico.buscarPorIdUsuario(usuario.getId_usuario());

		model.addAttribute("detalleDTO", dto);
		model.addAttribute("historial", historial);
		model.addAttribute("nombre", usuario.getNombre());
		model.addAttribute("apellido", usuario.getApellido());
		model.addAttribute("especialidad", medico.getObjEspecialidad().getNombre());

		return "Sub-Pages-Medico/detalleHistorialMedico";
	}

	@PostMapping("/historiales/actualizar")
	public String actualizarHistorial(@ModelAttribute HistorialDetalleMedicoDTO dto, HttpSession session) {

		Usuario usuario = (Usuario) session.getAttribute("usuarioLogueado");

		if (usuario == null || !usuario.getRol().equals("MEDICO")) {
			return "redirect:/ingresar";
		}

		Historial historial = repoHistorial.findById(dto.getIdHistorial()).orElse(null);

		if (historial != null) {
			historial.setDiagnostico(dto.getDiagnostico());
			historial.setTratamiento(dto.getTratamiento());
			historial.setObservaciones(dto.getObservaciones());

			repoHistorial.save(historial);

			for (RecetaDetalleDTO rDto : dto.getRecetas()) {
				if (rDto.getIdReceta() != null) {
					Receta receta = repoReceta.findById(rDto.getIdReceta()).orElse(null);

					if (receta != null) {
						receta.setMedicamento(rDto.getMedicamento());
						receta.setDosis(rDto.getDosis());
						receta.setFrecuencia(rDto.getFrecuencia());
						receta.setDuracion(rDto.getDuracion());

						repoReceta.save(receta);
					}
				}
			}
		}

		return "redirect:/medico/historiales/detalle/" + dto.getIdHistorial();
	}
}
