package com.medifarma.medicita.dto.medico;

import java.time.LocalDateTime;

public class ReconocimientoDTO {

	private LocalDateTime fecha;
	private Double monto;
	private String mensaje;

	public LocalDateTime getFecha() {
		return fecha;
	}

	public void setFecha(LocalDateTime fecha) {
		this.fecha = fecha;
	}

	public Double getMonto() {
		return monto;
	}

	public void setMonto(Double monto) {
		this.monto = monto;
	}

	public String getMensaje() {
		return mensaje;
	}

	public void setMensaje(String mensaje) {
		this.mensaje = mensaje;
	}
}
