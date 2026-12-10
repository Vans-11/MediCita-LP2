package com.medifarma.medicita.controller.admin;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.medifarma.medicita.dto.admin.PagoAdminDTO;
import com.medifarma.medicita.mapper.PagoMapper;
import com.medifarma.medicita.model.finanzas.Pago;
import com.medifarma.medicita.model.usuario.Usuario;
import com.medifarma.medicita.repository.finanzas.IPagoRepository;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/admin")
public class AdminFinanzasController {

	@Autowired
	private IPagoRepository pagoRepo;

	@GetMapping("/finanzas")
	public String listaFinanzas(@RequestParam(required = false) String fechaInicio,
			@RequestParam(required = false) String fechaFin, HttpSession session, Model model) {

		Usuario u = (Usuario) session.getAttribute("usuarioLogueado");
		if (u == null || !u.getRol().equals("ADMIN"))
			return "redirect:/ingresar";
		model.addAttribute("nombre", u.getNombre());
		model.addAttribute("apellido", u.getApellido());

		List<Pago> pagosRaw;
		Double total = 0.0;

		if (fechaInicio != null && !fechaInicio.isEmpty() && fechaFin != null && !fechaFin.isEmpty()) {
			LocalDateTime start = LocalDate.parse(fechaInicio).atStartOfDay();
			LocalDateTime end = LocalDate.parse(fechaFin).atTime(LocalTime.MAX);
			pagosRaw = pagoRepo.buscarPorFechas(start, end);
			total = pagoRepo.sumIngresosPorFechas(start, end);
			model.addAttribute("fInicio", fechaInicio);
			model.addAttribute("fFin", fechaFin);
		} else {
			pagosRaw = pagoRepo.findAll();
			total = pagoRepo.sumIngresosTotales();
		}

		List<PagoAdminDTO> listaDTO = pagosRaw.stream().map(PagoMapper::toAdminDTO).collect(Collectors.toList());

		model.addAttribute("pagos", listaDTO);
		model.addAttribute("totalIngresos", String.format("%.2f", total));
		return "Sub-Pages-Admin/finanzas";
	}
}