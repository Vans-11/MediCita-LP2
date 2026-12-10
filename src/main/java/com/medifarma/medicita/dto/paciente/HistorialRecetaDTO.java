package com.medifarma.medicita.dto.paciente;

import java.time.LocalDateTime;
import java.util.List;

public class HistorialRecetaDTO {

	private Integer idHistorial;
	private Integer idCita;
	private String motivo;
	private LocalDateTime fechaCita;
	private String especialidad;
	private String nombreMedico;

	private String diagnostico;
	private String tratamiento;
	private String observaciones;

	private List<RecetaItemDTO> recetas;

	public static class RecetaItemDTO {
		private String medicamento;
		private String dosis;
		private String frecuencia;
		private String duracion;

		public RecetaItemDTO(String medicamento, String dosis, String frecuencia, String duracion) {
			this.medicamento = medicamento;
			this.dosis = dosis;
			this.frecuencia = frecuencia;
			this.duracion = duracion;
		}

		public String getMedicamento() {
			return medicamento;
		}

		public String getDosis() {
			return dosis;
		}

		public String getFrecuencia() {
			return frecuencia;
		}

		public String getDuracion() {
			return duracion;
		}
	}

	// Getters y Setters
	public Integer getIdHistorial() {
		return idHistorial;
	}

	public void setIdHistorial(Integer idHistorial) {
		this.idHistorial = idHistorial;
	}

	public Integer getIdCita() {
		return idCita;
	}

	public void setIdCita(Integer idCita) {
		this.idCita = idCita;
	}

	public String getMotivo() {
		return motivo;
	}

	public void setMotivo(String motivo) {
		this.motivo = motivo;
	}

	public LocalDateTime getFechaCita() {
		return fechaCita;
	}

	public void setFechaCita(LocalDateTime fechaCita) {
		this.fechaCita = fechaCita;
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

	public String getDiagnostico() {
		return diagnostico;
	}

	public void setDiagnostico(String diagnostico) {
		this.diagnostico = diagnostico;
	}

	public String getTratamiento() {
		return tratamiento;
	}

	public void setTratamiento(String tratamiento) {
		this.tratamiento = tratamiento;
	}

	public String getObservaciones() {
		return observaciones;
	}

	public void setObservaciones(String obs) {
		this.observaciones = obs;
	}

	public List<RecetaItemDTO> getRecetas() {
		return recetas;
	}

	public void setRecetas(List<RecetaItemDTO> recetas) {
		this.recetas = recetas;
	}
}