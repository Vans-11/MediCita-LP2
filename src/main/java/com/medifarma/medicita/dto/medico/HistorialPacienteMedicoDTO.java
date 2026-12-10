package com.medifarma.medicita.dto.medico;

public class HistorialPacienteMedicoDTO {

	private Integer idPaciente;
	private String nombrePaciente;
	private Integer cantidadAtenciones;

	public Integer getIdPaciente() {
		return idPaciente;
	}

	public void setIdPaciente(Integer idPaciente) {
		this.idPaciente = idPaciente;
	}

	public String getNombrePaciente() {
		return nombrePaciente;
	}

	public void setNombrePaciente(String nombrePaciente) {
		this.nombrePaciente = nombrePaciente;
	}

	public Integer getCantidadAtenciones() {
		return cantidadAtenciones;
	}

	public void setCantidadAtenciones(Integer cantidadAtenciones) {
		this.cantidadAtenciones = cantidadAtenciones;
	}
}
