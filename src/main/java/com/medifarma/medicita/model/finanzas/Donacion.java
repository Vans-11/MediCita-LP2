package com.medifarma.medicita.model.finanzas;

import java.time.LocalDateTime;

import com.medifarma.medicita.model.usuario.Usuario;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "tb_Donacion")
public class Donacion {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id_donacion")
	private Integer id_donacion;

	@Column(name = "monto", nullable = false)
	private Double monto;

	@Column(name = "metodo_pago", length = 50, nullable = false)
	private String metodo_pago;

	@Column(name = "fecha_donacion", nullable = false)
	private LocalDateTime fecha_donacion;

	@Column(name = "mensaje", length = 250)
	private String mensaje;


	@Column(name = "id_usuario") // Permite nulos (anónimos)
	private Integer id_usuario;

	// Conexion
	@ManyToOne
	@JoinColumn(name = "id_usuario", insertable = false, updatable = false)
	private Usuario objUsuario;

	public Integer getId_donacion() {
		return id_donacion;
	}

	public void setId_donacion(Integer id_donacion) {
		this.id_donacion = id_donacion;
	}

	public Double getMonto() {
		return monto;
	}

	public void setMonto(Double monto) {
		this.monto = monto;
	}

	public String getMetodo_pago() {
		return metodo_pago;
	}

	public void setMetodo_pago(String metodo_pago) {
		this.metodo_pago = metodo_pago;
	}

	public LocalDateTime getFecha_donacion() {
		return fecha_donacion;
	}

	public void setFecha_donacion(LocalDateTime fecha_donacion) {
		this.fecha_donacion = fecha_donacion;
	}

	public String getMensaje() {
		return mensaje;
	}

	public void setMensaje(String mensaje) {
		this.mensaje = mensaje;
	}

	public Integer getId_usuario() {
		return id_usuario;
	}

	public void setId_usuario(Integer id_usuario) {
		this.id_usuario = id_usuario;
	}

	public Usuario getObjUsuario() {
		return objUsuario;
	}

	public void setObjUsuario(Usuario objUsuario) {
		this.objUsuario = objUsuario;
	}

}
