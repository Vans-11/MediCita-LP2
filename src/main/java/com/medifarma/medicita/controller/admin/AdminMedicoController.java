package com.medifarma.medicita.controller.admin;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.medifarma.medicita.dto.admin.MedicoAdminDTO;
import com.medifarma.medicita.mapper.MedicoMapper;
import com.medifarma.medicita.model.medico.Medico;
import com.medifarma.medicita.model.usuario.Usuario;
import com.medifarma.medicita.repository.cita.ICitaRepository;
import com.medifarma.medicita.repository.medico.IEspecialidadRepository;
import com.medifarma.medicita.repository.medico.IMedicoRepository;
import com.medifarma.medicita.repository.usuario.IUsuarioRepository;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/admin")
public class AdminMedicoController {

	@Autowired
	private IMedicoRepository medicoRepo;
	@Autowired
	private IUsuarioRepository usuarioRepo;
	@Autowired
	private IEspecialidadRepository especialidadRepo;

	@Autowired
	private ICitaRepository citaRepo;

	@GetMapping("/medicos")
	public String listaMedicos(HttpSession session, Model model) {
		Usuario u = (Usuario) session.getAttribute("usuarioLogueado");
		if (u == null || !u.getRol().equals("ADMIN"))
			return "redirect:/ingresar";
		model.addAttribute("nombre", u.getNombre());
		model.addAttribute("apellido", u.getApellido());

		List<MedicoAdminDTO> listaDTO = medicoRepo.findAll().stream().map(MedicoMapper::toAdminDTOCompleto)
				.collect(Collectors.toList());

		model.addAttribute("medicos", listaDTO);
		model.addAttribute("especialidades", especialidadRepo.findAll());
		return "Sub-Pages-Admin/Medicos";
	}

	@PostMapping("/medicos/registrar")
	public String registrarMedico(@RequestParam String nombre, @RequestParam String apellido, @RequestParam String dni,
			@RequestParam String email, @RequestParam String telefono, @RequestParam String username,
			@RequestParam String password, @RequestParam String cmp, @RequestParam Integer idEspecialidad,
			RedirectAttributes ra, HttpSession session) {

		Usuario u = (Usuario) session.getAttribute("usuarioLogueado");
		if (u == null || !u.getRol().equals("ADMIN"))
			return "redirect:/ingresar";

		Usuario nuevo = new Usuario();
		nuevo.setNombre(nombre);
		nuevo.setApellido(apellido);
		nuevo.setDni(dni);
		nuevo.setEmail(email);
		nuevo.setTelefono(telefono);
		nuevo.setUsername(username);
		nuevo.setPassword(password);
		nuevo.setRol("MEDICO");
		nuevo.setEstado("A");
		usuarioRepo.save(nuevo);

		Medico med = new Medico();
		med.setCmp(cmp);
		med.setId_usuario(nuevo.getId_usuario());
		med.setId_especialidad(idEspecialidad);
		medicoRepo.save(med);

		ra.addFlashAttribute("msg", "Médico registrado correctamente.");
		return "redirect:/admin/medicos";
	}

	@PostMapping("/medicos/toggle/{id}")
	public String toggleMedico(@PathVariable Integer id, RedirectAttributes ra, HttpSession session) {
		Usuario u = (Usuario) session.getAttribute("usuarioLogueado");
		if (u == null || !u.getRol().equals("ADMIN"))
			return "redirect:/ingresar";

		medicoRepo.findById(id).ifPresent(m -> {
			Usuario usr = m.getObjUsuario();
			if (usr != null) {
				usr.setEstado(usr.getEstado().equals("A") ? "I" : "A");
				usuarioRepo.save(usr);
			}
		});
		ra.addFlashAttribute("msg", "Estado del médico actualizado.");
		return "redirect:/admin/medicos";
	}

	@PostMapping("/medicos/cancelar-masivo/{idMedico}")
	public String cancelarCitasMedicoAusente(@PathVariable Integer idMedico, RedirectAttributes ra,
			HttpSession session) {
		Usuario u = (Usuario) session.getAttribute("usuarioLogueado");
		if (u == null || !u.getRol().equals("ADMIN"))
			return "redirect:/ingresar";

		try {
			citaRepo.cancelarCitasMasivasMedico(idMedico);
			ra.addFlashAttribute("msg",
					"Atención: Todas las reservas pendientes de este médico han sido canceladas. Proceda a coordinar reembolsos si aplica.");
		} catch (Exception e) {
			ra.addFlashAttribute("error", "Error al anular las citas.");
		}
		return "redirect:/admin/medicos";
	}
}