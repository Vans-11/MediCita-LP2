package com.medifarma.medicita.controller.paciente;

import java.util.List;
import java.util.stream.Collectors;
import java.util.function.Function;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.medifarma.medicita.dto.paciente.CitaDTO;
import com.medifarma.medicita.mapper.CitaMapper;
import com.medifarma.medicita.model.cita.Cita;
import com.medifarma.medicita.model.usuario.Usuario;
import com.medifarma.medicita.repository.cita.ICitaRepository;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/paciente")
public class listadoHistorialReceta {

	@Autowired
	private ICitaRepository repoCita;

	@GetMapping("/historial")
	public String listarHistoriales(HttpSession session, Model model) {
		Usuario usuario = (Usuario) session.getAttribute("usuarioLogueado");
		if (usuario == null)
			return "redirect:/ingresar";

		List<Cita> citasAtendidas = repoCita.buscarCitasAtendidasPorUsuarioId(usuario.getId_usuario());

		List<CitaDTO> listaDTO = citasAtendidas.stream()
				.collect(Collectors.toMap(Cita::getId_cita, Function.identity(), (c1, c2) -> c1)).values().stream()
				.map(CitaMapper::toCitaDTOHistorial).collect(Collectors.toList());

		model.addAttribute("listaHistoriales", listaDTO);
		return "Sub-Pages-Paciente/listadoHistorialReceta";
	}
}