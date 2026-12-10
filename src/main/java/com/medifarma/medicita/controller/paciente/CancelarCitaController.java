package com.medifarma.medicita.controller.paciente;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.medifarma.medicita.model.cita.Cita;
import com.medifarma.medicita.repository.cita.ICitaRepository;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/paciente")
public class CancelarCitaController {

	@Autowired
	private ICitaRepository repoCita;

	@PostMapping("/cancelar")
	public String cancelarCita(@RequestParam("idCita") Integer idCita, HttpSession session) {

		if (session.getAttribute("usuarioLogueado") == null) {
			return "redirect:/ingresar";
		}

		Cita cita = repoCita.findById(idCita).orElse(null);

		if (cita != null && cita.getEstado().equals("PENDIENTE")) {

			cita.setEstado("CANCELADA");
			repoCita.save(cita);
		}

		return "redirect:/paciente/dashboard";
	}
}