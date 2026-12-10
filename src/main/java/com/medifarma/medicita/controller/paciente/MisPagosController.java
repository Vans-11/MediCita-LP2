package com.medifarma.medicita.controller.paciente;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.medifarma.medicita.dto.paciente.PagoCitaDTO;
import com.medifarma.medicita.mapper.CitaMapper;
import com.medifarma.medicita.model.cita.Cita;
import com.medifarma.medicita.model.usuario.Usuario;
import com.medifarma.medicita.repository.cita.ICitaRepository;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/paciente")
public class MisPagosController {

	@Autowired
	private ICitaRepository repoCita;

	@GetMapping("/pagos")
	public String misPagos(HttpSession session, Model model) {
		Usuario usuario = (Usuario) session.getAttribute("usuarioLogueado");
		if (usuario == null)
			return "redirect:/ingresar";

		List<Cita> pendientesRaw = repoCita.buscarCitasPendientesPorUsuarioId(usuario.getId_usuario());

		List<Cita> pendientesFiltrados = pendientesRaw.stream()
				.filter(c -> c.getObjHorario() != null && c.getObjHorario().getObjMedico() != null
						&& c.getObjHorario().getObjMedico().getObjUsuario() != null
						&& c.getObjHorario().getObjMedico().getObjUsuario().getEstado().equals("A"))
				.collect(Collectors.toList());

		List<PagoCitaDTO> listaDTO = pendientesFiltrados.stream().map(CitaMapper::toPagoCitaDTOMisPagos)
				.collect(Collectors.toList());

		model.addAttribute("listaPagos", listaDTO);
		return "Sub-Pages-Paciente/MisPagos";
	}
}