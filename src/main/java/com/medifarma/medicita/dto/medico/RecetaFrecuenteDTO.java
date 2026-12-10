package com.medifarma.medicita.dto.medico;

public class RecetaFrecuenteDTO {

	private String medicamento;
	private String dosis;
	private String frecuencia;
	private String duracion;
	private Long vecesUsada;

	public String getMedicamento() {
		return medicamento;
	}

	public void setMedicamento(String medicamento) {
		this.medicamento = medicamento;
	}

	public String getDosis() {
		return dosis;
	}

	public void setDosis(String dosis) {
		this.dosis = dosis;
	}

	public String getFrecuencia() {
		return frecuencia;
	}

	public void setFrecuencia(String frecuencia) {
		this.frecuencia = frecuencia;
	}

	public String getDuracion() {
		return duracion;
	}

	public void setDuracion(String duracion) {
		this.duracion = duracion;
	}

	public Long getVecesUsada() {
		return vecesUsada;
	}

	public void setVecesUsada(Long vecesUsada) {
		this.vecesUsada = vecesUsada;
	}
}
