package com.medifarma.medicita.repository.medico;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.medifarma.medicita.model.medico.Especialidad;

@Repository
public interface IEspecialidadRepository extends JpaRepository<Especialidad, Integer> {

	boolean existsByNombre(String nombre);
}