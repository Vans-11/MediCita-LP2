package com.medifarma.medicita.mapper;

import com.medifarma.medicita.dto.admin.PacienteAdminDTO;
import com.medifarma.medicita.dto.paciente.PacienteDTO;
import com.medifarma.medicita.model.paciente.Paciente;
import com.medifarma.medicita.model.usuario.Usuario;

public class PacienteMapper {

	private PacienteMapper() {
	}

	/** Usado en AdminPacienteController. */
	public static PacienteAdminDTO toAdminDTO(Paciente p) {
		PacienteAdminDTO dto = new PacienteAdminDTO();
		dto.setIdPaciente(p.getId_paciente());
		dto.setSexo(p.getSexo());
		dto.setDireccion(p.getDireccion());
		if (p.getObjUsuario() != null) {
			dto.setNombreCompleto(p.getObjUsuario().getNombre() + " " + p.getObjUsuario().getApellido());
			dto.setDni(p.getObjUsuario().getDni());
			dto.setEmail(p.getObjUsuario().getEmail());
			dto.setTelefono(p.getObjUsuario().getTelefono());
			dto.setEstado(p.getObjUsuario().getEstado());
		} else {
			dto.setNombreCompleto("-");
			dto.setEstado("I");
		}
		return dto;
	}

	/**
	 * Usado en PacienteController cuando el perfil del paciente está completo
	 * (fecha_nacimiento, sexo y direccion no son null). El caso de perfil
	 * incompleto se mantiene en el controller porque es lógica de presentación,
	 * no transformación de datos.
	 */
	public static PacienteDTO toPacienteDTOCompleto(Usuario usuario, Paciente p) {
		PacienteDTO dto = new PacienteDTO();
		dto.setNombre(usuario.getNombre());
		dto.setApellido(usuario.getApellido());
		dto.setFechaNacimiento(p.getFecha_nacimiento());
		dto.setSexo(p.getSexo());
		dto.setDireccion(p.getDireccion());
		return dto;
	}
}
