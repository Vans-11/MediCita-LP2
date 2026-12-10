package com.medifarma.medicita.model.cita;
import java.time.LocalDateTime;

import com.medifarma.medicita.model.paciente.Paciente;
import com.medifarma.medicita.model.medico.Horario;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "tb_Cita")
@Data
public class Cita {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id_cita")
	private Integer id_cita;

	@Column(name = "motivo", length = 250, nullable = false)
	private String motivo;

	@Column(name = "estado", length = 20, nullable = false)
	private String estado;

	@Column(name = "fecha_registro", nullable = false)
	private LocalDateTime fecha_registro;

	@Column(name = "id_paciente", nullable = false)
	private Integer id_paciente;

	@Column(name = "id_horario", nullable = false)
	private Integer id_horario;

	// Conexiones
	@ManyToOne
	@JoinColumn(name = "id_paciente", insertable = false, updatable = false)
	private Paciente objPaciente;

	@OneToOne
	@JoinColumn(name = "id_horario", insertable = false, updatable = false)
	private Horario objHorario;

	public Integer getId_cita() {
		return id_cita;
	}

	public void setId_cita(Integer id_cita) {
		this.id_cita = id_cita;
	}

	public String getMotivo() {
		return motivo;
	}

	public void setMotivo(String motivo) {
		this.motivo = motivo;
	}

	public String getEstado() {
		return estado;
	}

	public void setEstado(String estado) {
		this.estado = estado;
	}

	public LocalDateTime getFecha_registro() {
		return fecha_registro;
	}

	public void setFecha_registro(LocalDateTime fecha_registro) {
		this.fecha_registro = fecha_registro;
	}

	public Integer getId_paciente() {
		return id_paciente;
	}

	public void setId_paciente(Integer id_paciente) {
		this.id_paciente = id_paciente;
	}

	public Integer getId_horario() {
		return id_horario;
	}

	public void setId_horario(Integer id_horario) {
		this.id_horario = id_horario;
	}

	public Paciente getObjPaciente() {
		return objPaciente;
	}

	public void setObjPaciente(Paciente objPaciente) {
		this.objPaciente = objPaciente;
	}

	public Horario getObjHorario() {
		return objHorario;
	}

	public void setObjHorario(Horario objHorario) {
		this.objHorario = objHorario;
	}

}
