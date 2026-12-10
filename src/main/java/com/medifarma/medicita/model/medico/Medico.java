package com.medifarma.medicita.model.medico;

import com.medifarma.medicita.model.usuario.Usuario;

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
@Table(name = "tb_Medico")
@Data
public class Medico {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id_medico")
	private Integer id_medico;

	@Column(name = "cmp", length = 20, nullable = false)
	private String cmp;

	@Column(name = "id_usuario", nullable = false)
	private Integer id_usuario;

	@Column(name = "id_especialidad", nullable = false)
	private Integer id_especialidad;

	@OneToOne
	@JoinColumn(name = "id_usuario", insertable = false, updatable = false)
	private Usuario objUsuario;

	@ManyToOne
	@JoinColumn(name = "id_especialidad", insertable = false, updatable = false)
	private Especialidad objEspecialidad;

	public Integer getId_medico() {
		return id_medico;
	}

	public void setId_medico(Integer id_medico) {
		this.id_medico = id_medico;
	}

	public String getCmp() {
		return cmp;
	}

	public void setCmp(String cmp) {
		this.cmp = cmp;
	}

	public Integer getId_usuario() {
		return id_usuario;
	}

	public void setId_usuario(Integer id_usuario) {
		this.id_usuario = id_usuario;
	}

	public Integer getId_especialidad() {
		return id_especialidad;
	}

	public void setId_especialidad(Integer id_especialidad) {
		this.id_especialidad = id_especialidad;
	}

	public Usuario getObjUsuario() {
		return objUsuario;
	}

	public void setObjUsuario(Usuario objUsuario) {
		this.objUsuario = objUsuario;
	}

	public Especialidad getObjEspecialidad() {
		return objEspecialidad;
	}

	public void setObjEspecialidad(Especialidad objEspecialidad) {
		this.objEspecialidad = objEspecialidad;
	}

}