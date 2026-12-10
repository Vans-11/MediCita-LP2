package com.medifarma.medicita.mapper;

import com.medifarma.medicita.dto.admin.EspecialidadAdminDTO;
import com.medifarma.medicita.model.medico.Especialidad;

public class EspecialidadMapper {

	private EspecialidadMapper() {
	}

	public static EspecialidadAdminDTO toAdminDTO(Especialidad e) {
		EspecialidadAdminDTO dto = new EspecialidadAdminDTO();
		dto.setIdEspecialidad(e.getId_especialidad());
		dto.setNombre(e.getNombre());
		dto.setEstado(e.getEstado());
		return dto;
	}
}
