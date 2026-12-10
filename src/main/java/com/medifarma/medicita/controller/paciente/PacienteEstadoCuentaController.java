package com.medifarma.medicita.controller.paciente;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.medifarma.medicita.dto.paciente.EstadoCuentaDTO;
import com.medifarma.medicita.mapper.DonacionMapper;
import com.medifarma.medicita.mapper.PagoMapper;
import com.medifarma.medicita.model.usuario.Usuario;
import com.medifarma.medicita.repository.finanzas.IDonacionRepository;
import com.medifarma.medicita.repository.finanzas.IPagoRepository;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/paciente")
public class PacienteEstadoCuentaController {

	@Autowired
	private IPagoRepository pagoRepo;
	@Autowired
	private IDonacionRepository donacionRepo;

	@GetMapping("/estado-cuenta")
	public String verEstadoCuenta(HttpSession session, Model model) {
		Usuario usuario = (Usuario) session.getAttribute("usuarioLogueado");
		if (usuario == null)
			return "redirect:/ingresar";

		List<EstadoCuentaDTO> transacciones = new ArrayList<>();

		pagoRepo.buscarPagosPorUsuario(usuario.getId_usuario())
				.forEach(p -> transacciones.add(PagoMapper.toEstadoCuentaDTO(p)));

		donacionRepo.buscarDonacionesPorUsuario(usuario.getId_usuario())
				.forEach(d -> transacciones.add(DonacionMapper.toEstadoCuentaDTO(d)));

		Collections.sort(transacciones);
		Double totalGastado = transacciones.stream().mapToDouble(EstadoCuentaDTO::getMonto).sum();

		model.addAttribute("transacciones", transacciones);
		model.addAttribute("totalGastado", String.format("%.2f", totalGastado));

		return "Sub-Pages-Paciente/estadocuenta";
	}
}