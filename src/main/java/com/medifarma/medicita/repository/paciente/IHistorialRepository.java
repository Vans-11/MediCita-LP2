package com.medifarma.medicita.repository.paciente;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.medifarma.medicita.model.paciente.Historial;

@Repository
public interface IHistorialRepository extends JpaRepository<Historial, Integer> {

	@Query("SELECT h FROM Historial h WHERE h.id_cita = :idCita")
	Optional<Historial> buscarPorIdCita(@Param("idCita") Integer idCita);

	@Query("""
			SELECT h
			FROM Historial h
			WHERE h.objCita.objHorario.objMedico.id_medico = :idMedico
			ORDER BY h.objCita.objHorario.fecha DESC,
			         h.objCita.objHorario.hora_inicio DESC
			""")
	List<Historial> buscarHistorialesPorMedico(@Param("idMedico") Integer idMedico);

	@Query("""
			SELECT h
			FROM Historial h
			WHERE h.objCita.objHorario.objMedico.id_medico = :idMedico
			AND h.objCita.objPaciente.id_paciente = :idPaciente
			ORDER BY h.objCita.objHorario.fecha DESC,
			         h.objCita.objHorario.hora_inicio DESC
			""")
	List<Historial> buscarHistorialesPorMedicoYPaciente(@Param("idMedico") Integer idMedico,
			@Param("idPaciente") Integer idPaciente);

	@Query("""
			SELECT h
			FROM Historial h
			WHERE h.objCita.objPaciente.id_paciente = :idPaciente
			ORDER BY h.objCita.objHorario.fecha DESC,
			         h.objCita.objHorario.hora_inicio DESC
			""")
	List<Historial> buscarTodoElHistorialPorPaciente(@Param("idPaciente") Integer idPaciente);
}