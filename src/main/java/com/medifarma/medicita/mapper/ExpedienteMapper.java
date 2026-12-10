package com.medifarma.medicita.mapper;

import java.util.List;
import java.util.stream.Collectors;

import com.medifarma.medicita.dto.medico.ExpedienteEntradaDTO;
import com.medifarma.medicita.dto.medico.RecetaDetalleDTO;
import com.medifarma.medicita.model.cita.Receta;
import com.medifarma.medicita.model.medico.Medico;
import com.medifarma.medicita.model.paciente.Historial;

public class ExpedienteMapper {

	private ExpedienteMapper() {
	}

	public static ExpedienteEntradaDTO toExpedienteEntradaDTO(Historial h, List<Receta> recetas) {
		ExpedienteEntradaDTO dto = new ExpedienteEntradaDTO();

		dto.setDiagnostico(h.getDiagnostico());
		dto.setTratamiento(h.getTratamiento());
		dto.setObservaciones(h.getObservaciones());

		if (h.getObjCita() != null) {
			dto.setMotivo(h.getObjCita().getMotivo());

			if (h.getObjCita().getObjHorario() != null) {
				dto.setFecha(h.getObjCita().getObjHorario().getFecha());

				Medico medico = h.getObjCita().getObjHorario().getObjMedico();
				if (medico != null) {
					if (medico.getObjUsuario() != null) {
						dto.setNombreMedico(
								medico.getObjUsuario().getNombre() + " " + medico.getObjUsuario().getApellido());
					} else {
						dto.setNombreMedico("Médico no disponible");
					}
					dto.setEspecialidad(
							medico.getObjEspecialidad() != null ? medico.getObjEspecialidad().getNombre() : "N/A");
				}
			}
		}

		dto.setRecetas(recetas.stream().map(r -> {
			RecetaDetalleDTO rd = new RecetaDetalleDTO();
			rd.setIdReceta(r.getId_receta());
			rd.setMedicamento(r.getMedicamento());
			rd.setDosis(r.getDosis());
			rd.setFrecuencia(r.getFrecuencia());
			rd.setDuracion(r.getDuracion());
			return rd;
		}).collect(Collectors.toList()));

		return dto;
	}
}
