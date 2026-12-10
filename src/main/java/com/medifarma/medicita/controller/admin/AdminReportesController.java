package com.medifarma.medicita.controller.admin;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.medifarma.medicita.dto.admin.RankingDTO;
import com.medifarma.medicita.model.usuario.Usuario;
import com.medifarma.medicita.repository.cita.ICitaRepository;
import com.medifarma.medicita.repository.finanzas.IDonacionRepository;
import com.medifarma.medicita.repository.cita.IRecetaRepository;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/admin")
public class AdminReportesController {

	@Autowired
	private ICitaRepository citaRepo;
	@Autowired
	private IDonacionRepository donacionRepo;
	@Autowired
	private IRecetaRepository recetaRepo;

	@GetMapping("/reportes")
	public String verReportes(HttpSession session, Model model) {
		Usuario u = (Usuario) session.getAttribute("usuarioLogueado");
		if (u == null || !u.getRol().equals("ADMIN"))
			return "redirect:/ingresar";
		model.addAttribute("nombre", u.getNombre());
		model.addAttribute("apellido", u.getApellido());

		List<RankingDTO> topEsp = citaRepo.rankingEspecialidades().stream().limit(5).map(obj -> {
			RankingDTO dto = new RankingDTO();
			dto.setNombre((String) obj[0]);
			dto.setValor(obj[1].toString() + " citas");
			return dto;
		}).collect(Collectors.toList());

		List<RankingDTO> topMed = citaRepo.rankingMedicosAtenciones().stream().limit(5).map(obj -> {
			RankingDTO dto = new RankingDTO();
			dto.setNombre("Dr(a). " + obj[0] + " " + obj[1]);
			dto.setValor(obj[2].toString() + " atenciones");
			return dto;
		}).collect(Collectors.toList());

		List<RankingDTO> topDon = donacionRepo.rankingMedicosDonaciones().stream().limit(5).map(obj -> {
			RankingDTO dto = new RankingDTO();
			dto.setNombre("Dr(a). " + obj[0] + " " + obj[1]);
			dto.setValor("S/ " + String.format("%.2f", obj[2]));
			return dto;
		}).collect(Collectors.toList());

		List<RankingDTO> topFarmacia = recetaRepo.rankingMedicamentos().stream().limit(10).map(obj -> {
			RankingDTO dto = new RankingDTO();
			dto.setNombre((String) obj[0]);
			dto.setValor(obj[1].toString() + " recetados");
			return dto;
		}).collect(Collectors.toList());

		model.addAttribute("topEsp", topEsp);
		model.addAttribute("topMed", topMed);
		model.addAttribute("topDon", topDon);
		model.addAttribute("topFarmacia", topFarmacia);

		return "Sub-Pages-Admin/reportes";
	}
}