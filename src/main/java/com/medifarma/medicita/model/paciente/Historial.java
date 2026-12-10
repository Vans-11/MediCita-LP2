package com.medifarma.medicita.model.paciente;

import com.medifarma.medicita.model.cita.Cita;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "tb_Historial")
@Data

public class Historial {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id_historial")
	private Integer id_historial;

	@Column(name = "diagnostico", nullable = false)
	private String diagnostico;

	@Column(name = "tratamiento", nullable = false)
	private String tratamiento;

	@Column(name = "observaciones")
	private String observaciones;

	@Column(name = "id_cita", nullable = false)
	private Integer id_cita;

	// Conexion
	@OneToOne
	@JoinColumn(name = "id_cita", insertable = false, updatable = false)
	private Cita objCita;

	public Integer getId_historial() {
		return id_historial;
	}

	public void setId_historial(Integer id_historial) {
		this.id_historial = id_historial;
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

	public Integer getId_cita() {
		return id_cita;
	}

	public void setId_cita(Integer id_cita) {
		this.id_cita = id_cita;
	}

	public Cita getObjCita() {
		return objCita;
	}

	public void setObjCita(Cita objCita) {
		this.objCita = objCita;
	}

}
