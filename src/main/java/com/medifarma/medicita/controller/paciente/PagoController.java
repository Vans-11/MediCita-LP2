package com.medifarma.medicita.controller.paciente;

import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.medifarma.medicita.dto.paciente.PagoCitaDTO;
import com.medifarma.medicita.mapper.CitaMapper;
import com.medifarma.medicita.model.cita.Cita;
import com.medifarma.medicita.model.finanzas.Pago;
import com.medifarma.medicita.model.usuario.Usuario;
import com.medifarma.medicita.repository.cita.ICitaRepository;
import com.medifarma.medicita.repository.finanzas.IPagoRepository;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/paciente")
public class PagoController {

	@Autowired
	private ICitaRepository repoCita;
	@Autowired
	private IPagoRepository repoPago;

	@GetMapping("/pagar/{idCita}")
	public String mostrarPantallaPago(@PathVariable Integer idCita, HttpSession session, Model model) {
		Usuario usuario = (Usuario) session.getAttribute("usuarioLogueado");
		if (usuario == null)
			return "redirect:/ingresar";

		Cita cita = repoCita.findById(idCita).orElse(null);

		if (cita != null && cita.getEstado().equals("PENDIENTE")) {

			if (cita.getObjHorario() != null && cita.getObjHorario().getObjMedico() != null
					&& cita.getObjHorario().getObjMedico().getObjUsuario() != null) {
				if (!cita.getObjHorario().getObjMedico().getObjUsuario().getEstado().equals("A")) {
					return "redirect:/paciente/dashboard";
				}
			}

			PagoCitaDTO dto = CitaMapper.toPagoCitaDTOPago(cita);

			model.addAttribute("pagoInfo", dto);
			return "Sub-Pages-Paciente/realizarPago";
		}

		return "redirect:/paciente/dashboard";
	}

	@PostMapping("/procesar-pago")
	public String procesarPago(@RequestParam("idCita") Integer idCita, @RequestParam("monto") Double monto,
			@RequestParam("metodoPago") String metodoPago, HttpSession session) {

		Usuario usuario = (Usuario) session.getAttribute("usuarioLogueado");
		if (usuario == null)
			return "redirect:/ingresar";

		Cita cita = repoCita.findById(idCita).orElse(null);

		if (cita != null && cita.getEstado().equals("PENDIENTE")) {

			if (cita.getObjHorario() != null && cita.getObjHorario().getObjMedico() != null
					&& cita.getObjHorario().getObjMedico().getObjUsuario() != null) {
				if (!cita.getObjHorario().getObjMedico().getObjUsuario().getEstado().equals("A")) {
					return "redirect:/paciente/dashboard";
				}
			}

			Pago nuevoPago = new Pago();
			nuevoPago.setObjCita(cita);
			nuevoPago.setId_cita(cita.getId_cita());
			nuevoPago.setMonto(monto);
			nuevoPago.setMetodo_pago(metodoPago);
			nuevoPago.setFecha_pago(LocalDateTime.now());

			repoPago.save(nuevoPago);

			cita.setEstado("RESERVA");
			repoCita.save(cita);

			return "redirect:/paciente/dashboard";
		}

		return "redirect:/paciente/dashboard";
	}
}