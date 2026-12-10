package com.medifarma.medicita.mapper;

import com.medifarma.medicita.dto.paciente.HorarioDisponibleDTO;
import com.medifarma.medicita.model.medico.Horario;

public class HorarioMapper {

	private HorarioMapper() {
	}

	/**
	 * Versión usada en ReservarCitaController: muestra nombre y apellido completos del médico.
	 */
	public static HorarioDisponibleDTO toDisponibleDTOConNombre(Horario h) {
		HorarioDisponibleDTO dto = new HorarioDisponibleDTO();
		dto.setIdHorario(h.getId_horario());
		dto.setFecha(h.getFecha());
		dto.setHoraInicio(h.getHora_inicio());
		dto.setHoraFin(h.getHora_fin());

		if (h.getObjMedico() != null) {
			dto.setNombreMedico("Dr(a). " + h.getObjMedico().getObjUsuario().getNombre() + " "
					+ h.getObjMedico().getObjUsuario().getApellido());
			dto.setEspecialidad(
					h.getObjMedico().getObjEspecialidad() != null ? h.getObjMedico().getObjEspecialidad().getNombre()
							: "N/A");
		}
		return dto;
	}

	/**
	 * Versión usada en PacienteReprogramarController: muestra solo el apellido del médico.
	 * (El filtro previo en ese controller garantiza que objMedico y objUsuario no sean null,
	 * por eso aquí no se valida igual que en la versión "ConNombre".)
	 */
	public static HorarioDisponibleDTO toDisponibleDTOConApellido(Horario h) {
		HorarioDisponibleDTO dto = new HorarioDisponibleDTO();
		dto.setIdHorario(h.getId_horario());
		dto.setFecha(h.getFecha());
		dto.setHoraInicio(h.getHora_inicio());
		dto.setHoraFin(h.getHora_fin());
		dto.setNombreMedico("Dr(a). " + h.getObjMedico().getObjUsuario().getApellido());
		dto.setEspecialidad(
				h.getObjMedico().getObjEspecialidad() != null ? h.getObjMedico().getObjEspecialidad().getNombre()
						: "N/A");
		return dto;
	}
}
