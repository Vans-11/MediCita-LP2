package com.medifarma.medicita.mapper;

import java.util.List;
import java.util.stream.Collectors;

import com.medifarma.medicita.dto.paciente.HistorialRecetaDTO;
import com.medifarma.medicita.model.cita.Cita;
import com.medifarma.medicita.model.cita.Receta;
import com.medifarma.medicita.model.medico.Medico;
import com.medifarma.medicita.model.paciente.Historial;

public class HistorialMapper {

	private HistorialMapper() {
	}

	/**
	 * Copia los datos de la Cita (motivo, fecha, médico, especialidad) al DTO.
	 * No crea el DTO ni maneja el caso "cita no encontrada": eso sigue en el
	 * controller porque es control de flujo, no transformación de datos.
	 */
	public static void copiarDatosCita(Cita cita, HistorialRecetaDTO dto) {
		dto.setMotivo(cita.getMotivo());

		if (cita.getObjHorario() != null) {
			dto.setFechaCita(cita.getObjHorario().getFecha().atTime(cita.getObjHorario().getHora_inicio()));
			Medico medico = cita.getObjHorario().getObjMedico();
			if (medico != null && medico.getObjUsuario() != null) {
				dto.setNombreMedico(medico.getObjUsuario().getNombre() + " " + medico.getObjUsuario().getApellido());
				dto.setEspecialidad(medico.getObjEspecialidad() != null ? medico.getObjEspecialidad().getNombre() : "N/A");
			}
		}
	}

	/** Copia los datos del Historial (diagnóstico, tratamiento, observaciones) al DTO. */
	public static void copiarDatosHistorial(Historial historial, HistorialRecetaDTO dto) {
		dto.setIdHistorial(historial.getId_historial());
		dto.setDiagnostico(historial.getDiagnostico());
		dto.setTratamiento(historial.getTratamiento());
		dto.setObservaciones(historial.getObservaciones());
	}

	/** Convierte la lista de Receta a la lista de RecetaItemDTO embebida en HistorialRecetaDTO. */
	public static List<HistorialRecetaDTO.RecetaItemDTO> toRecetaItemDTOList(List<Receta> recetas) {
		return recetas.stream()
				.map(r -> new HistorialRecetaDTO.RecetaItemDTO(r.getMedicamento(), r.getDosis(), r.getFrecuencia(),
						r.getDuracion()))
				.collect(Collectors.toList());
	}
}
