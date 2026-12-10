package com.medifarma.medicita.controller.admin;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.medifarma.medicita.dto.admin.GenerarHorarioDTO;
import com.medifarma.medicita.dto.admin.MedicoAdminDTO;
import com.medifarma.medicita.mapper.MedicoMapper;
import com.medifarma.medicita.model.medico.Horario;
import com.medifarma.medicita.model.usuario.Usuario;
import com.medifarma.medicita.repository.medico.IHorarioRepository;
import com.medifarma.medicita.repository.medico.IMedicoRepository;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/admin")
public class AdminHorarioController {

	@Autowired
	private IHorarioRepository horarioRepo;
	@Autowired
	private IMedicoRepository medicoRepo;

	@GetMapping("/horarios")
	public String mostrarGestorHorarios(HttpSession session, Model model) {
		Usuario u = (Usuario) session.getAttribute("usuarioLogueado");
		if (u == null || !u.getRol().equals("ADMIN"))
			return "redirect:/ingresar";
		model.addAttribute("nombre", u.getNombre());
		model.addAttribute("apellido", u.getApellido());

		List<MedicoAdminDTO> medicos = medicoRepo.findAll().stream()
				.filter(m -> m.getObjUsuario() != null && m.getObjUsuario().getEstado().equals("A"))
				.map(MedicoMapper::toAdminDTOResumen).collect(Collectors.toList());

		model.addAttribute("medicos", medicos);

		model.addAttribute("horarioDTO", new GenerarHorarioDTO());

		return "Sub-Pages-Admin/horarios";
	}

	@PostMapping("/horarios/generar")
	public String generarHorariosMasivos(@ModelAttribute GenerarHorarioDTO dto, HttpSession session,
			RedirectAttributes ra) {

		Usuario u = (Usuario) session.getAttribute("usuarioLogueado");
		if (u == null || !u.getRol().equals("ADMIN"))
			return "redirect:/ingresar";

		try {
			LocalDate start = LocalDate.parse(dto.getFechaInicio());
			LocalDate end = LocalDate.parse(dto.getFechaFin());
			LocalTime tStart = LocalTime.parse(dto.getHoraInicio());
			LocalTime tEnd = LocalTime.parse(dto.getHoraFin());

			if (start.isAfter(end) || tStart.isAfter(tEnd)) {
				ra.addFlashAttribute("error",
						"Error: Las fechas u horas de inicio no pueden ser mayores a las de fin.");
				return "redirect:/admin/horarios";
			}

			List<Horario> nuevosHorarios = new ArrayList<>();

			for (LocalDate date = start; !date.isAfter(end); date = date.plusDays(1)) {
				LocalTime current = tStart;

				while (!current.plusMinutes(dto.getIntervalo()).isAfter(tEnd)) {
					Horario h = new Horario();
					h.setId_medico(dto.getIdMedico());
					h.setFecha(date);
					h.setHora_inicio(current);
					h.setHora_fin(current.plusMinutes(dto.getIntervalo()));

					nuevosHorarios.add(h);

					current = current.plusMinutes(dto.getIntervalo());
				}
			}

			horarioRepo.saveAll(nuevosHorarios);
			ra.addFlashAttribute("msg", "¡Éxito! Se han generado " + nuevosHorarios.size() + " turnos disponibles.");

		} catch (Exception e) {
			ra.addFlashAttribute("error", "Ocurrió un error crítico al generar los horarios. Verifica los datos.");
		}

		return "redirect:/admin/horarios";
	}

	@PostMapping("/horarios/limpiar")
	public String limpiarHorariosAntiguos(HttpSession session, RedirectAttributes ra) {
		Usuario u = (Usuario) session.getAttribute("usuarioLogueado");
		if (u == null || !u.getRol().equals("ADMIN"))
			return "redirect:/ingresar";

		try {
			horarioRepo.limpiarHorariosAntiguos(LocalDate.now());
			ra.addFlashAttribute("msg",
					"Limpieza exitosa: Se eliminaron los horarios pasados sin reservas para liberar base de datos.");
		} catch (Exception e) {
			ra.addFlashAttribute("error", "Error al limpiar la base de datos.");
		}
		return "redirect:/admin/horarios";
	}
}