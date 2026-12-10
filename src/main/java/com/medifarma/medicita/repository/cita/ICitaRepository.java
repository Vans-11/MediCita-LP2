package com.medifarma.medicita.repository.cita;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.medifarma.medicita.model.cita.Cita;

import jakarta.transaction.Transactional;

@Repository
public interface ICitaRepository extends JpaRepository<Cita, Integer> {

	@Query("SELECT c FROM Cita c JOIN c.objPaciente p WHERE p.id_usuario = :idUsuario")
	List<Cita> buscarCitasDirectoPorUsuarioId(@Param("idUsuario") Integer idUsuario);

	@Query("SELECT c FROM Cita c WHERE c.estado = 'ATENDIDA' AND c.id_paciente = "
			+ "(SELECT p.id_paciente FROM Paciente p WHERE p.id_usuario = :idUsuario)")
	List<Cita> buscarCitasAtendidasPorUsuarioId(@Param("idUsuario") Integer idUsuario);

	@Query("SELECT c FROM Cita c WHERE c.estado = 'PENDIENTE' AND c.id_paciente = "
			+ "(SELECT p.id_paciente FROM Paciente p WHERE p.id_usuario = :idUsuario)")
	List<Cita> buscarCitasPendientesPorUsuarioId(@Param("idUsuario") Integer idUsuario);

	@Query("""
			SELECT c
			FROM Cita c
			WHERE c.objHorario.objMedico.id_medico = :idMedico
			AND c.estado IN ('PENDIENTE', 'RESERVA')
			ORDER BY c.objHorario.fecha ASC,
			         c.objHorario.hora_inicio ASC
			""")
	List<Cita> buscarCitasHoyPorMedico(@Param("idMedico") Integer idMedico);

	@Query("""
			SELECT c
			FROM Cita c
			WHERE c.objHorario.objMedico.id_medico = :idMedico
			AND c.estado='ATENDIDA'
			""")
	List<Cita> buscarAtendidasPorMedico(@Param("idMedico") Integer idMedico);

	@Query("""
			SELECT c
			FROM Cita c
			WHERE c.objHorario.objMedico.id_medico = :idMedico
			AND c.estado IN ('ATENDIDA', 'CANCELADA', 'AUSENTE')
			ORDER BY c.objHorario.fecha DESC,
			         c.objHorario.hora_inicio DESC
			""")
	List<Cita> buscarAgendaFinalizadasPorMedico(@Param("idMedico") Integer idMedico);

	@Query("SELECT e.nombre, COUNT(c) FROM Cita c JOIN c.objHorario h JOIN h.objMedico m JOIN m.objEspecialidad e GROUP BY e.nombre ORDER BY COUNT(c) DESC")
	List<Object[]> rankingEspecialidades();

	@Query("SELECT u.nombre, u.apellido, COUNT(c) FROM Cita c JOIN c.objHorario h JOIN h.objMedico m JOIN m.objUsuario u WHERE c.estado = 'ATENDIDA' GROUP BY u.nombre, u.apellido ORDER BY COUNT(c) DESC")
	List<Object[]> rankingMedicosAtenciones();

	@Modifying
	@Transactional
	@Query("UPDATE Cita c SET c.estado = 'CANCELADA' WHERE c.estado IN ('PENDIENTE', 'RESERVA') AND c.id_horario IN (SELECT h.id_horario FROM Horario h WHERE h.id_medico = :idMedico)")
	void cancelarCitasMasivasMedico(@Param("idMedico") Integer idMedico);

	@Query("SELECT m.objUsuario.nombre, m.objUsuario.apellido, e.nombre, m.objUsuario.id_usuario, COUNT(c) "
			+ "FROM Cita c JOIN c.objHorario h JOIN h.objMedico m JOIN m.objEspecialidad e "
			+ "WHERE c.id_paciente = (SELECT p.id_paciente FROM Paciente p WHERE p.id_usuario = :idUsuario) "
			+ "AND c.estado = 'ATENDIDA' "
			+ "GROUP BY m.objUsuario.nombre, m.objUsuario.apellido, e.nombre, m.objUsuario.id_usuario "
			+ "ORDER BY COUNT(c) DESC")
	List<Object[]> findTopMedicosFrecuentes(@Param("idUsuario") Integer idUsuario);

	@Query("""
			SELECT c
			FROM Cita c
			WHERE c.objHorario.objMedico.id_medico = :idMedico
			AND c.estado = 'ATENDIDA'
			ORDER BY c.objHorario.fecha DESC,
			         c.objHorario.hora_inicio DESC
			""")
	List<Cita> buscarPacientesAtendidosPorMedico(@Param("idMedico") Integer idMedico);

}