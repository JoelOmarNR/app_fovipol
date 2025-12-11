package pe.gob.fovipol.app_fovipol.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import pe.gob.fovipol.app_fovipol.entity.Aplicacion;

import java.util.List;

@Repository
public interface AplicacionRepository extends JpaRepository<Aplicacion, Long> {

    /**
     * Por ahora devolvemos TODAS las aplicaciones activas y visibles por defecto.
     * Más adelante aquí filtraremos por roles de Keycloak y tabla APLICACION_ROL_KEYCLOAK.
     *
     * El parámetro idUsuario se mantiene para que el controller compile
     * y luego podamos usarlo cuando incorporemos favoritos/permisos por usuario.
     */
    @Query("""
            SELECT a
            FROM Aplicacion a
            WHERE a.estado = 'ACTIVA'
              AND (a.esVisibleDefecto = 'S' OR a.esVisibleDefecto IS NULL)
            ORDER BY a.orden ASC, a.nombre ASC
            """)
    List<Aplicacion> findAplicacionesAutorizadas(Long idUsuario);
}
