package com.medifarma.medicita.controller.paciente;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import com.medifarma.medicita.dto.paciente.HistorialRecetaDTO;
import com.medifarma.medicita.mapper.HistorialMapper;
import com.medifarma.medicita.model.cita.Cita;
import com.medifarma.medicita.model.cita.Receta;
import com.medifarma.medicita.model.paciente.Historial;
import com.medifarma.medicita.model.usuario.Usuario;
import com.medifarma.medicita.repository.cita.ICitaRepository;
import com.medifarma.medicita.repository.paciente.IHistorialRepository;
import com.medifarma.medicita.repository.cita.IRecetaRepository;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/paciente")
public class verHistorialReceta {

	@Autowired
	private ICitaRepository repoCita;
	@Autowired
	private IHistorialRepository repoHistorial;
	@Autowired
	private IRecetaRepository repoReceta;

	@GetMapping("/historial-receta/{idCita}")
	public String verDetalleHistorial(@PathVariable Integer idCita, HttpSession session, Model model) {

		Usuario usuario = (Usuario) session.getAttribute("usuarioLogueado");
		if (usuario == null)
			return "redirect:/ingresar";

		HistorialRecetaDTO dto = new HistorialRecetaDTO();
		dto.setIdCita(idCita);

		Cita cita = repoCita.findById(idCita).orElse(null);

		if (cita == null) {
			dto.setMotivo("Error: Cita no encontrada.");
			model.addAttribute("historial", dto);
			return "Sub-Pages-Paciente/historialReceta";
		}

		HistorialMapper.copiarDatosCita(cita, dto);

		Optional<Historial> optHistorial = repoHistorial.buscarPorIdCita(idCita);
		if (optHistorial.isEmpty()) {
			dto.setDiagnostico("Aún no se ha registrado un diagnóstico.");
			dto.setTratamiento("Aún no se ha registrado un tratamiento.");
			dto.setObservaciones("Ninguna.");
			model.addAttribute("historial", dto);
			return "Sub-Pages-Paciente/historialReceta";
		}

		Historial historial = optHistorial.get();
		HistorialMapper.copiarDatosHistorial(historial, dto);

		List<Receta> recetasBD = repoReceta
				.buscarPorIdHistorial(historial.getId_historial());
		if (recetasBD != null && !recetasBD.isEmpty()) {
			dto.setRecetas(HistorialMapper.toRecetaItemDTOList(recetasBD));
		}

		model.addAttribute("historial", dto);
		return "Sub-Pages-Paciente/historialReceta";
	}
}