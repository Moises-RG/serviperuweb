package com.mycompany.serviperuweb.repository;

import com.mycompany.serviperuweb.model.SolicitudForm;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface SolicitudRepository extends JpaRepository<SolicitudForm, Long> {

    @Modifying
    @Query("update SolicitudForm s set s.estado = :estado where s.id = :id")
    int actualizarEstado(@Param("id") Long id, @Param("estado") String estado);
}
