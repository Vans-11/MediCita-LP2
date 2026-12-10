package com.medifarma.medicita.controller.medico;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.medifarma.medicita.model.cita.Cita;
import com.medifarma.medicita.model.medico.Medico;
import com.medifarma.medicita.model.usuario.Usuario;
import com.medifarma.medicita.repository.cita.ICitaRepository;
import com.medifarma.medicita.repository.finanzas.IDonacionRepository;
import com.medifarma.medicita.repository.medico.IHorarioRepository;
import com.medifarma.medicita.repository.medico.IMedicoRepository;
import com.medifarma.medicita.repository.usuario.IUsuarioRepository;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/medico")
public class MedicoController {

	@Autowired
	private IMedicoRepository repoMedico;

	@Autowired
	private ICitaRepository repoCita;

	@Autowired
	private IDonacionRepository repoDonacion;

	@Autowired
	private IHorarioRepository repoHorario;

	@Autowired
	private IUsuarioRepository repoUsuario;

	@GetMapping("/dashboard")
	public String mostrarDashboardMedico(HttpSession session, Model model) {

		Usuario usuario = (Usuario) session.getAttribute("usuarioLogueado");

		if (usuario == null || !usuario.getRol().equals("MEDICO")) {
			return "redirect:/ingresar";
		}

		model.addAttribute("nombre", usuario.getNombre());
		model.addAttribute("apellido", usuario.getApellido());
		model.addAttribute("email", usuario.getEmail());
		model.addAttribute("telefono", usuario.getTelefono());

		Medico medico = repoMedico.buscarPorIdUsuario(usuario.getId_usuario());

		if (medico != null) {

			model.addAttribute("especialidad", medico.getObjEspecialidad().getNombre());

			model.addAttribute("citasPendientesHoy", repoCita.buscarCitasHoyPorMedico(medico.getId_medico()).size());

			model.addAttribute("pacientesAtendidosMes",
					repoCita.buscarAtendidasPorMedico(medico.getId_medico()).size());

			Double totalDonado = repoDonacion.sumDonacionesPorUsuario(usuario.getId_usuario());
			model.addAttribute("totalReconocimientos", String.format("%.2f", totalDonado != null ? totalDonado : 0.0));

			model.addAttribute("horariosDisponibles",
					repoHorario.findHorariosDisponiblesPorMedico(medico.getId_medico()).size());

		} else {

			model.addAttribute("especialidad", "");
			model.addAttribute("citasPendientesHoy", 0);
			model.addAttribute("pacientesAtendidosMes", 0);
			model.addAttribute("totalReconocimientos", "0.00");
			model.addAttribute("horariosDisponibles", 0);

		}

		return "Sub-Pages-Medico/principalMedico";

	}

	@GetMapping("/cancelar-cita/{idCita}")

	public String cancelarCitaDesdeModal(@PathVariable Integer idCita) {
		Cita cita = repoCita.findById(idCita).orElse(null);

		if (cita != null) {
			cita.setEstado("CANCELADA");
			repoCita.save(cita);
		}

		return "redirect:/medico/citas-hoy";
	}

	// Funcionalidad: marcar que el paciente no se presentó a su cita.
	// Distinto de "CANCELADA" (que implica que el médico o la clínica
	// anularon la cita): aquí la cita estaba vigente y el paciente
	// simplemente no llegó.
	//
	// IMPORTANTE: este valor 'AUSENTE' debe agregarse al CHECK CK_Cita_Estado
	// de la base de datos antes de usar este endpoint (ver script aparte).
	@GetMapping("/marcar-ausente/{idCita}")
	public String marcarAusente(@PathVariable Integer idCita) {
		Cita cita = repoCita.findById(idCita).orElse(null);

		if (cita != null) {
			cita.setEstado("AUSENTE");
			repoCita.save(cita);
		}

		return "redirect:/medico/citas-hoy";
	}

	// Formulario "Actualizar mis datos" del dashboard (telefono y email).
	@PostMapping("/actualizar-perfil")
	public String actualizarPerfil(@RequestParam("telefono") String telefono, @RequestParam("email") String email,
			HttpSession session) {

		Usuario usuarioSesion = (Usuario) session.getAttribute("usuarioLogueado");

		if (usuarioSesion == null || !usuarioSesion.getRol().equals("MEDICO")) {
			return "redirect:/ingresar";
		}

		Usuario usuario = repoUsuario.findById(usuarioSesion.getId_usuario()).orElse(null);

		if (usuario != null) {
			usuario.setTelefono(telefono);
			usuario.setEmail(email);
			repoUsuario.save(usuario);

			session.setAttribute("usuarioLogueado", usuario);
		}

		return "redirect:/medico/dashboard";
	}
}