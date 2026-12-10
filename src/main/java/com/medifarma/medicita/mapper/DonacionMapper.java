package com.medifarma.medicita.mapper;

import com.medifarma.medicita.dto.admin.DonacionAdminDTO;
import com.medifarma.medicita.dto.paciente.EstadoCuentaDTO;
import com.medifarma.medicita.model.finanzas.Donacion;
import com.medifarma.medicita.util.FechaUtil;

public class DonacionMapper {

	private DonacionMapper() {
	}

	/** Usado en AdminDonacionController. */
	public static DonacionAdminDTO toAdminDTO(Donacion d) {
		DonacionAdminDTO dto = new DonacionAdminDTO();
		dto.setIdDonacion(d.getId_donacion());
		dto.setMonto(d.getMonto());
		dto.setMetodoPago(d.getMetodo_pago());
		dto.setMensaje(d.getMensaje() != null ? d.getMensaje() : "-");
		dto.setFecha(FechaUtil.formatearFechaHora(d.getFecha_donacion()));
		dto.setDonante(
				d.getObjUsuario() != null ? d.getObjUsuario().getNombre() + " " + d.getObjUsuario().getApellido()
						: "Anónimo");
		return dto;
	}

	/** Usado en PacienteEstadoCuentaController (una donación es una fila más del estado de cuenta). */
	public static EstadoCuentaDTO toEstadoCuentaDTO(Donacion d) {
		EstadoCuentaDTO dto = new EstadoCuentaDTO();
		dto.setFechaObj(d.getFecha_donacion());
		dto.setFechaString(FechaUtil.formatearFechaHora(d.getFecha_donacion()));
		dto.setTipo("Donación");
		dto.setDetalle("Aporte voluntario");
		dto.setDestino(d.getObjUsuario() != null ? "Dr(a). " + d.getObjUsuario().getApellido() : "Anónimo");
		dto.setMetodoPago(d.getMetodo_pago());
		dto.setMonto(d.getMonto());
		return dto;
	}
}
