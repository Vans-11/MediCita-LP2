package com.medifarma.medicita.model.finanzas;

import java.time.LocalDateTime;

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
@Table(name = "tb_Pago")
@Data

public class Pago {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id_pago")
	private Integer id_pago;

	@Column(name = "monto", nullable = false)
	private Double monto;

	@Column(name = "metodo_pago", length = 50, nullable = false)
	private String metodo_pago;

	@Column(name = "fecha_pago", nullable = false)
	private LocalDateTime fecha_pago;

	@Column(name = "id_cita", nullable = false)
	private Integer id_cita;

	@OneToOne
	@JoinColumn(name = "id_cita", insertable = false, updatable = false)
	private Cita objCita;

	public Integer getId_pago() {
		return id_pago;
	}

	public void setId_pago(Integer id_pago) {
		this.id_pago = id_pago;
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

	public LocalDateTime getFecha_pago() {
		return fecha_pago;
	}

	public void setFecha_pago(LocalDateTime fecha_pago) {
		this.fecha_pago = fecha_pago;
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