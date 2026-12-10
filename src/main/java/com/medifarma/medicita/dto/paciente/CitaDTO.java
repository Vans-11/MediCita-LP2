package com.medifarma.medicita.dto.paciente;

import java.time.LocalDateTime;

public class CitaDTO {
	private Integer idCita;
	private String especialidad;
	private String nombreMedico;
	private LocalDateTime fechaCita;
	private String estado;
	private Integer idUsuarioMedico; 
	public Integer getIdCita() {
		return idCita;
	}

	public void setIdCita(Integer idCita) {
		this.idCita = idCita;
	}

	public String getEspecialidad() {
		return especialidad;
	}

	public void setEspecialidad(String especialidad) {
		this.especialidad = especialidad;
	}

	public String getNombreMedico() {
		return nombreMedico;
	}

	public void setNombreMedico(String nombreMedico) {
		this.nombreMedico = nombreMedico;
	}

	public LocalDateTime getFechaCita() {
		return fechaCita;
	}

	public void setFechaCita(LocalDateTime fechaCita) {
		this.fechaCita = fechaCita;
	}

	public String getEstado() {
		return estado;
	}

	public void setEstado(String estado) {
		this.estado = estado;
	}

	public Integer getIdUsuarioMedico() {
		return idUsuarioMedico;
	}

	public void setIdUsuarioMedico(Integer idUsuarioMedico) {
		this.idUsuarioMedico = idUsuarioMedico;
	}
}