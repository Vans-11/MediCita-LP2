package com.medifarma.medicita.model.cita;

import com.medifarma.medicita.model.paciente.Historial;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "tb_Receta")
@Data

public class Receta {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id_receta")
	private Integer id_receta;

	@Column(name = "medicamento", length = 100, nullable = false)
	private String medicamento;

	@Column(name = "dosis", length = 100, nullable = false)
	private String dosis;

	@Column(name = "frecuencia", length = 100, nullable = false)
	private String frecuencia;

	@Column(name = "duracion", length = 100, nullable = false)
	private String duracion;

	@Column(name = "id_historial", nullable = false)
	private Integer id_historial;

	@ManyToOne
	@JoinColumn(name = "id_historial", insertable = false, updatable = false)
	private Historial objHistorial;

	public Integer getId_receta() {
		return id_receta;
	}

	public void setId_receta(Integer id_receta) {
		this.id_receta = id_receta;
	}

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

	public Integer getId_historial() {
		return id_historial;
	}

	public void setId_historial(Integer id_historial) {
		this.id_historial = id_historial;
	}

	public Historial getObjHistorial() {
		return objHistorial;
	}

	public void setObjHistorial(Historial objHistorial) {
		this.objHistorial = objHistorial;
	}

}
