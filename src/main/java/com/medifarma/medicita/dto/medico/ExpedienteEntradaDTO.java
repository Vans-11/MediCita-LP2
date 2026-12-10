package com.medifarma.medicita.dto.medico;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class ExpedienteEntradaDTO {

	private LocalDate fecha;
	private String nombreMedico;
	private String especialidad;
	private String motivo;
	private String diagnostico;
	private String tratamiento;
	private String observaciones;
	private List<RecetaDetalleDTO> recetas = new ArrayList<>();

	public LocalDate getFecha() {
		return fecha;
	}

	public void setFecha(LocalDate fecha) {
		this.fecha = fecha;
	}

	public String getNombreMedico() {
		return nombreMedico;
	}

	public void setNombreMedico(String nombreMedico) {
		this.nombreMedico = nombreMedico;
	}

	public String getEspecialidad() {
		return especialidad;
	}

	public void setEspecialidad(String especialidad) {
		this.especialidad = especialidad;
	}

	public String getMotivo() {
		return motivo;
	}

	public void setMotivo(String motivo) {
		this.motivo = motivo;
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

	public void setObservaciones(String observaciones) {
		this.observaciones = observaciones;
	}

	public List<RecetaDetalleDTO> getRecetas() {
		return recetas;
	}

	public void setRecetas(List<RecetaDetalleDTO> recetas) {
		this.recetas = recetas;
	}
}
