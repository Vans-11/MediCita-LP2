package com.medifarma.medicita.mapper;

import com.medifarma.medicita.dto.admin.CitaAdminDTO;
import com.medifarma.medicita.dto.paciente.CitaDTO;
import com.medifarma.medicita.dto.paciente.PagoCitaDTO;
import com.medifarma.medicita.model.cita.Cita;
import com.medifarma.medicita.model.medico.Medico;
import com.medifarma.medicita.util.FechaUtil;

public class CitaMapper {

	private CitaMapper() {
	}

	/** Usado en AdminCitaController. */
	public static CitaAdminDTO toAdminDTO(Cita c) {
		CitaAdminDTO dto = new CitaAdminDTO();
		dto.setIdCita(c.getId_cita());
		dto.setMotivo(c.getMotivo());
		dto.setEstado(c.getEstado());

		dto.setPaciente(c.getObjPaciente() != null && c.getObjPaciente().getObjUsuario() != null
				? c.getObjPaciente().getObjUsuario().getNombre() + " " + c.getObjPaciente().getObjUsuario().getApellido()
				: "-");

		if (c.getObjHorario() != null) {
			dto.setFechaHora(FechaUtil.formatearFechaHora(c.getObjHorario().getFecha().atTime(c.getObjHorario().getHora_inicio())));
			if (c.getObjHorario().getObjMedico() != null) {
				dto.setMedico("Dr(a). " + c.getObjHorario().getObjMedico().getObjUsuario().getNombre() + " "
						+ c.getObjHorario().getObjMedico().getObjUsuario().getApellido());
				dto.setEspecialidad(c.getObjHorario().getObjMedico().getObjEspecialidad() != null
						? c.getObjHorario().getObjMedico().getObjEspecialidad().getNombre()
						: "-");
			}
		} else {
			dto.setFechaHora("-");
			dto.setMedico("-");
			dto.setEspecialidad("-");
		}
		return dto;
	}

	/**
	 * Usado en listarMisCitas: incluye idUsuarioMedico y usa "Médico No Asignado"
	 * como fallback cuando no hay médico.
	 */
	public static CitaDTO toCitaDTO(Cita c) {
		CitaDTO dto = new CitaDTO();
		dto.setIdCita(c.getId_cita());
		dto.setEstado(c.getEstado());

		if (c.getObjHorario() != null) {
			dto.setFechaCita(c.getObjHorario().getFecha().atTime(c.getObjHorario().getHora_inicio()));

			Medico medico = c.getObjHorario().getObjMedico();
			if (medico != null) {
				if (medico.getObjEspecialidad() != null) {
					dto.setEspecialidad(medico.getObjEspecialidad().getNombre());
				} else {
					dto.setEspecialidad("Sin especialidad");
				}

				if (medico.getObjUsuario() != null) {
					dto.setNombreMedico(medico.getObjUsuario().getNombre() + " " + medico.getObjUsuario().getApellido());
					dto.setIdUsuarioMedico(medico.getObjUsuario().getId_usuario());
				} else {
					dto.setNombreMedico("Médico No Asignado");
				}
			}
		}
		return dto;
	}

	/**
	 * Usado en listadoHistorialReceta: NO llena idUsuarioMedico y usa "Sin asignar"
	 * como fallback (distinto de toCitaDTO).
	 */
	public static CitaDTO toCitaDTOHistorial(Cita c) {
		CitaDTO dto = new CitaDTO();
		dto.setIdCita(c.getId_cita());
		dto.setEstado(c.getEstado());

		if (c.getObjHorario() != null) {
			dto.setFechaCita(c.getObjHorario().getFecha().atTime(c.getObjHorario().getHora_inicio()));

			Medico medico = c.getObjHorario().getObjMedico();
			if (medico != null) {
				dto.setEspecialidad(
						medico.getObjEspecialidad() != null ? medico.getObjEspecialidad().getNombre() : "Sin especialidad");
				dto.setNombreMedico(medico.getObjUsuario() != null
						? medico.getObjUsuario().getNombre() + " " + medico.getObjUsuario().getApellido()
						: "Sin asignar");
			}
		}
		return dto;
	}

	/**
	 * Usado en MisPagosController. Fallback de especialidad: "Sin especialidad".
	 * Si objUsuario es null, nombreMedico queda sin asignar (igual que el código original).
	 */
	public static PagoCitaDTO toPagoCitaDTOMisPagos(Cita c) {
		PagoCitaDTO dto = new PagoCitaDTO();
		dto.setIdCita(c.getId_cita());
		dto.setMonto(50.00);

		if (c.getObjHorario() != null) {
			dto.setFechaCita(c.getObjHorario().getFecha().atTime(c.getObjHorario().getHora_inicio()));
			Medico medico = c.getObjHorario().getObjMedico();
			if (medico != null) {
				dto.setEspecialidad(medico.getObjEspecialidad() != null ? medico.getObjEspecialidad().getNombre()
						: "Sin especialidad");
				if (medico.getObjUsuario() != null) {
					dto.setNombreMedico("Dr(a). " + medico.getObjUsuario().getNombre() + " "
							+ medico.getObjUsuario().getApellido());
				}
			}
		}
		return dto;
	}

	/**
	 * Usado en PagoController. Fallback de especialidad: "N/A". Solo chequea
	 * objMedico != null (no objUsuario) antes de leer nombre/apellido, igual
	 * que el código original.
	 */
	public static PagoCitaDTO toPagoCitaDTOPago(Cita c) {
		PagoCitaDTO dto = new PagoCitaDTO();
		dto.setIdCita(c.getId_cita());
		dto.setMonto(50.00);

		if (c.getObjHorario() != null) {
			dto.setFechaCita(c.getObjHorario().getFecha().atTime(c.getObjHorario().getHora_inicio()));
			if (c.getObjHorario().getObjMedico() != null) {
				dto.setNombreMedico("Dr(a). " + c.getObjHorario().getObjMedico().getObjUsuario().getNombre() + " "
						+ c.getObjHorario().getObjMedico().getObjUsuario().getApellido());
				dto.setEspecialidad(c.getObjHorario().getObjMedico().getObjEspecialidad() != null
						? c.getObjHorario().getObjMedico().getObjEspecialidad().getNombre()
						: "N/A");
			}
		}
		return dto;
	}
}
