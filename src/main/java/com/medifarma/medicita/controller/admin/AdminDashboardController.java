package com.medifarma.medicita.controller.admin;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.medifarma.medicita.model.usuario.Usuario;
import com.medifarma.medicita.repository.medico.IEspecialidadRepository;
import com.medifarma.medicita.repository.medico.IMedicoRepository;
import com.medifarma.medicita.repository.paciente.IPacienteRepository;
import com.medifarma.medicita.repository.finanzas.IPagoRepository;
import com.medifarma.medicita.repository.usuario.IUsuarioRepository;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/admin")
public class AdminDashboardController {

	@Autowired
	private IPacienteRepository pacienteRepo;
	@Autowired
	private IMedicoRepository medicoRepo;
	@Autowired
	private IEspecialidadRepository especialidadRepo;
	@Autowired
	private IPagoRepository pagoRepo;
	@Autowired
	private IUsuarioRepository usuarioRepo;

	@GetMapping("/dashboard")
	public String dashboard(HttpSession session, Model model) {
		Usuario u = (Usuario) session.getAttribute("usuarioLogueado");
		if (u == null || !u.getRol().equals("ADMIN"))
			return "redirect:/ingresar";

		model.addAttribute("nombre", u.getNombre());
		model.addAttribute("apellido", u.getApellido());

		model.addAttribute("totalPacientes", pacienteRepo.count());
		model.addAttribute("totalMedicos", medicoRepo.count());
		model.addAttribute("totalEspecialidades", especialidadRepo.count());
		model.addAttribute("ingresosMes", String.format("%.2f", pagoRepo.sumIngresosTotales()));

		return "Sub-Pages-Admin/principalAdmin";
	}

	@PostMapping("/actualizar-password")
	public String cambiarPassword(@RequestParam String nuevaPassword, @RequestParam String confirmarPassword,
			HttpSession session, RedirectAttributes ra) {
		Usuario u = (Usuario) session.getAttribute("usuarioLogueado");
		if (u == null || !u.getRol().equals("ADMIN"))
			return "redirect:/ingresar";

		if (!nuevaPassword.equals(confirmarPassword)) {
			ra.addFlashAttribute("error", "Las contraseñas no coinciden.");
			return "redirect:/admin/dashboard";
		}

		u.setPassword(nuevaPassword);
		usuarioRepo.save(u);
		ra.addFlashAttribute("msg", "Contraseña actualizada correctamente.");
		return "redirect:/admin/dashboard";
	}
}