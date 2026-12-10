package com.medifarma.medicita.dto.paciente;

import java.time.LocalDateTime;

public class EstadoCuentaDTO implements Comparable<EstadoCuentaDTO> {
	private LocalDateTime fechaObj;
	private String fechaString;
	private String tipo;
	private String detalle;
	private String destino;
	private String metodoPago;
	private Double monto;

	@Override
	public int compareTo(EstadoCuentaDTO o) {
		return o.fechaObj.compareTo(this.fechaObj);
	}

	// --- GETTERS Y SETTERS ---
	public LocalDateTime getFechaObj() {
		return fechaObj;
	}

	public void setFechaObj(LocalDateTime fechaObj) {
		this.fechaObj = fechaObj;
	}

	public String getFechaString() {
		return fechaString;
	}

	public void setFechaString(String fechaString) {
		this.fechaString = fechaString;
	}

	public String getTipo() {
		return tipo;
	}

	public void setTipo(String tipo) {
		this.tipo = tipo;
	}

	public String getDetalle() {
		return detalle;
	}

	public void setDetalle(String detalle) {
		this.detalle = detalle;
	}

	public String getDestino() {
		return destino;
	}

	public void setDestino(String destino) {
		this.destino = destino;
	}

	public String getMetodoPago() {
		return metodoPago;
	}

	public void setMetodoPago(String metodoPago) {
		this.metodoPago = metodoPago;
	}

	public Double getMonto() {
		return monto;
	}

	public void setMonto(Double monto) {
		this.monto = monto;
	}
}