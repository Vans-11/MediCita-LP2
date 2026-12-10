package com.medifarma.medicita.mapper;

import com.medifarma.medicita.dto.admin.MedicoAdminDTO;
import com.medifarma.medicita.model.medico.Medico;

public class MedicoMapper {

	private MedicoMapper() {
	}

	/**
	 * Versión resumida usada en AdminHorarioController: solo nombre, cmp y especialidad
	 * (no llena dni/email/estado porque la vista de horarios no los muestra).
	 */
	public static MedicoAdminDTO toAdminDTOResumen(Medico m) {
		MedicoAdminDTO dto = new MedicoAdminDTO();
		dto.setIdMedico(m.getId_medico());
		dto.setNombreCompleto(m.getObjUsuario().getNombre() + " " + m.getObjUsuario().getApellido());
		dto.setCmp(m.getCmp());
		dto.setEspecialidad(m.getObjEspecialidad() != null ? m.getObjEspecialidad().getNombre() : "General");
		return dto;
	}

	/**
	 * Versión completa usada en AdminMedicoController: incluye dni/email/estado,
	 * con manejo de usuario nulo.
	 */
	public static MedicoAdminDTO toAdminDTOCompleto(Medico m) {
		MedicoAdminDTO dto = new MedicoAdminDTO();
		dto.setIdMedico(m.getId_medico());
		dto.setCmp(m.getCmp());
		dto.setEspecialidad(m.getObjEspecialidad() != null ? m.getObjEspecialidad().getNombre() : "-");
		if (m.getObjUsuario() != null) {
			dto.setNombreCompleto(m.getObjUsuario().getNombre() + " " + m.getObjUsuario().getApellido());
			dto.setDni(m.getObjUsuario().getDni());
			dto.setEmail(m.getObjUsuario().getEmail());
			dto.setEstado(m.getObjUsuario().getEstado());
		} else {
			dto.setNombreCompleto("-");
			dto.setEstado("I");
		}
		return dto;
	}
}
