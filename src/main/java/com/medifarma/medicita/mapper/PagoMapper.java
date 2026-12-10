package com.medifarma.medicita.mapper;

import com.medifarma.medicita.dto.admin.PagoAdminDTO;
import com.medifarma.medicita.dto.paciente.EstadoCuentaDTO;
import com.medifarma.medicita.model.finanzas.Pago;
import com.medifarma.medicita.util.FechaUtil;

public class PagoMapper {

	private PagoMapper() {
	}

	/** Usado en AdminFinanzasController. */
	public static PagoAdminDTO toAdminDTO(Pago p) {
		PagoAdminDTO dto = new PagoAdminDTO();
		dto.setIdPago(p.getId_pago());
		dto.setMonto(p.getMonto());
		dto.setMetodoPago(p.getMetodo_pago());
		dto.setFecha(FechaUtil.formatearFechaHora(p.getFecha_pago()));
		dto.setPaciente(p.getObjCita() != null && p.getObjCita().getObjPaciente() != null
				&& p.getObjCita().getObjPaciente().getObjUsuario() != null
						? p.getObjCita().getObjPaciente().getObjUsuario().getNombre() + " "
								+ p.getObjCita().getObjPaciente().getObjUsuario().getApellido()
						: "-");
		return dto;
	}

	/** Usado en PacienteEstadoCuentaController (un pago es una fila más del estado de cuenta). */
	public static EstadoCuentaDTO toEstadoCuentaDTO(Pago p) {
		EstadoCuentaDTO dto = new EstadoCuentaDTO();
		dto.setFechaObj(p.getFecha_pago());
		dto.setFechaString(FechaUtil.formatearFechaHora(p.getFecha_pago()));
		dto.setTipo("Consulta");
		dto.setDetalle(p.getObjCita() != null ? p.getObjCita().getMotivo() : "-");

		if (p.getObjCita() != null && p.getObjCita().getObjHorario() != null
				&& p.getObjCita().getObjHorario().getObjMedico() != null) {
			dto.setDestino("Dr(a). " + p.getObjCita().getObjHorario().getObjMedico().getObjUsuario().getApellido());
		} else {
			dto.setDestino("-");
		}

		dto.setMetodoPago(p.getMetodo_pago());
		dto.setMonto(p.getMonto());
		return dto;
	}
}
