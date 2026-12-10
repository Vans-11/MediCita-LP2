package com.medifarma.medicita.dto.medico;

import java.util.ArrayList;
import java.util.List;

public class HistorialDetalleMedicoDTO {

	private Integer idHistorial;
	private String diagnostico;
	private String tratamiento;
	private String observaciones;
	private List<RecetaDetalleDTO> recetas = new ArrayList<>();

	public Integer getIdHistorial() {
		return idHistorial;
	}

	public void setIdHistorial(Integer idHistorial) {
		this.idHistorial = idHistorial;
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
