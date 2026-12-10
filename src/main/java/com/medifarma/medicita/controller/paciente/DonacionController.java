package com.medifarma.medicita.controller.paciente;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.medifarma.medicita.model.finanzas.Donacion;
import com.medifarma.medicita.model.medico.Medico;
import com.medifarma.medicita.model.usuario.Usuario;
import com.medifarma.medicita.repository.finanzas.IDonacionRepository;
import com.medifarma.medicita.repository.medico.IMedicoRepository;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/paciente")
public class DonacionController {

	@Autowired
	private IDonacionRepository repoDonacion;

	@Autowired
	private IMedicoRepository repoMedico;

	@GetMapping("/donar")
	public String mostrarFormulario(@RequestParam(value = "idDoctor", required = false) Integer idDoctor, Model model) {

		List<Medico> listaMedicos = repoMedico.findAll().stream().filter(m -> m.getObjUsuario() != null
				&& m.getObjEspecialidad() != null && m.getObjUsuario().getEstado().equals("A"))
				.collect(Collectors.toList());

		model.addAttribute("medicos", listaMedicos);
		model.addAttribute("idDoctorSeleccionado", idDoctor);

		return "Sub-Pages-Paciente/hacerDonacion";
	}

	@PostMapping("/donar")
	public String procesarDonacion(@RequestParam("idDoctorUsuario") Integer idDoctorUsuario,
			@RequestParam("monto") Double monto, @RequestParam("metodoPago") String metodoPago,
			@RequestParam(value = "mensaje", required = false) String mensaje, HttpSession session) {

		Usuario pacienteLogueado = (Usuario) session.getAttribute("usuarioLogueado");
		if (pacienteLogueado == null)
			return "redirect:/ingresar";

		if (monto > 99999999.00) {
			return "redirect:/paciente/dashboard";
		}

		Donacion nuevaDonacion = new Donacion();

		Usuario doctorDestino = new Usuario();
		doctorDestino.setId_usuario(idDoctorUsuario);
		nuevaDonacion.setObjUsuario(doctorDestino);

		try {
			nuevaDonacion.setId_usuario(idDoctorUsuario);
		} catch (Exception e) {
		}

		String textoMensaje = (mensaje != null && !mensaje.trim().isEmpty()) ? mensaje
				: "Gracias por su excelente atención.";
		String mensajeFinal = "De " + pacienteLogueado.getNombre() + " " + pacienteLogueado.getApellido() + ": "
				+ textoMensaje;

		nuevaDonacion.setMonto(monto);
		nuevaDonacion.setMetodo_pago(metodoPago);
		nuevaDonacion.setMensaje(mensajeFinal);
		nuevaDonacion.setFecha_donacion(LocalDateTime.now());

		repoDonacion.save(nuevaDonacion);

		return "redirect:/paciente/dashboard";
	}
}