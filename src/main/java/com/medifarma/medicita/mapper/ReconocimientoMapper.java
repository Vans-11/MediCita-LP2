package com.medifarma.medicita.mapper;

import com.medifarma.medicita.dto.medico.ReconocimientoDTO;
import com.medifarma.medicita.model.finanzas.Donacion;

public class ReconocimientoMapper {

	private ReconocimientoMapper() {
	}

	public static ReconocimientoDTO toReconocimientoDTO(Donacion d) {
		ReconocimientoDTO dto = new ReconocimientoDTO();
		dto.setFecha(d.getFecha_donacion());
		dto.setMonto(d.getMonto());
		dto.setMensaje(d.getMensaje() != null && !d.getMensaje().isBlank() ? d.getMensaje() : "Sin mensaje.");
		return dto;
	}
}
