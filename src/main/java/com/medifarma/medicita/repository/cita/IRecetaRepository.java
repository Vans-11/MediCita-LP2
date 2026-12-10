package com.medifarma.medicita.repository.cita;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import com.medifarma.medicita.model.cita.Receta;

@Repository
public interface IRecetaRepository extends JpaRepository<Receta, Integer> {

	@Query("SELECT r FROM Receta r WHERE r.id_historial = :idHistorial")
	List<Receta> buscarPorIdHistorial(@Param("idHistorial") Integer idHistorial);

	@Query("SELECT r.medicamento, COUNT(r.id_receta) FROM Receta r GROUP BY r.medicamento ORDER BY COUNT(r.id_receta) DESC")
	List<Object[]> rankingMedicamentos();

	@Query("""
			SELECT r.medicamento, r.dosis, r.frecuencia, r.duracion, COUNT(r.id_receta) as veces
			FROM Receta r
			WHERE r.objHistorial.objCita.objHorario.objMedico.id_medico = :idMedico
			GROUP BY r.medicamento, r.dosis, r.frecuencia, r.duracion
			ORDER BY veces DESC
			""")
	List<Object[]> recetasMasFrecuentesPorMedico(@Param("idMedico") Integer idMedico);
}