package com.medifarma.medicita.dto.medico;

import java.util.ArrayList;
import java.util.List;

public class AtencionMedicaDTO {

	private Integer idCita;
	private String diagnostico;
	private String tratamiento;
	private String observaciones;

	private List<RecetaMedicaDTO> recetas = new ArrayList<>();

	public Integer getIdCita() { return idCita; }
	public void setIdCita(Integer idCita) { this.idCita = idCita; }

	public String getDiagnostico() { return diagnostico; }
	public void setDiagnostico(String diagnostico) { this.diagnostico = diagnostico; }

	public String getTratamiento() { return tratamiento; }
	public void setTratamiento(String tratamiento) { this.tratamiento = tratamiento; }

	public String getObservaciones() { return observaciones; }
	public void setObservaciones(String observaciones) { this.observaciones = observaciones; }

	public List<RecetaMedicaDTO> getRecetas() { return recetas; }
	public void setRecetas(List<RecetaMedicaDTO> recetas) { this.recetas = recetas; }
}
