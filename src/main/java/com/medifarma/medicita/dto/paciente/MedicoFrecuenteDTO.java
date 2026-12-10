package com.medifarma.medicita.dto.paciente;

public class MedicoFrecuenteDTO {
	private String nombreCompleto;
	private String especialidad;
	private Integer idUsuarioMedico;
	private Long atenciones;

	public String getNombreCompleto() {
		return nombreCompleto;
	}

	public void setNombreCompleto(String nombreCompleto) {
		this.nombreCompleto = nombreCompleto;
	}

	public String getEspecialidad() {
		return especialidad;
	}

	public void setEspecialidad(String especialidad) {
		this.especialidad = especialidad;
	}

	public Integer getIdUsuarioMedico() {
		return idUsuarioMedico;
	}

	public void setIdUsuarioMedico(Integer idUsuarioMedico) {
		this.idUsuarioMedico = idUsuarioMedico;
	}

	public Long getAtenciones() {
		return atenciones;
	}

	public void setAtenciones(Long atenciones) {
		this.atenciones = atenciones;
	}
}