package com.medifarma.medicita.dto.medico;

import java.time.LocalDate;

public class PacienteAtendidoMedicoDTO {

	private Integer idPaciente;
	private String nombrePaciente;
	private String dni;
	private String sexo;
	private LocalDate ultimaAtencion;
	private Integer totalAtenciones;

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

	public String getDni() {
		return dni;
	}

	public void setDni(String dni) {
		this.dni = dni;
	}

	public String getSexo() {
		return sexo;
	}

	public void setSexo(String sexo) {
		this.sexo = sexo;
	}

	public LocalDate getUltimaAtencion() {
		return ultimaAtencion;
	}

	public void setUltimaAtencion(LocalDate ultimaAtencion) {
		this.ultimaAtencion = ultimaAtencion;
	}

	public Integer getTotalAtenciones() {
		return totalAtenciones;
	}

	public void setTotalAtenciones(Integer totalAtenciones) {
		this.totalAtenciones = totalAtenciones;
	}
}
