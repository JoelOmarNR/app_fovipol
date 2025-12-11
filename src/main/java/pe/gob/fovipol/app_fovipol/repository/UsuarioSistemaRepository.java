package pe.gob.fovipol.app_fovipol.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import pe.gob.fovipol.app_fovipol.entity.Aplicacion;
import pe.gob.fovipol.app_fovipol.entity.UsuarioSistema;

import java.util.List;
import java.util.Optional;

@Repository
public interface UsuarioSistemaRepository extends JpaRepository<UsuarioSistema, Long> {

    Optional<UsuarioSistema> findByIdKeycloak(String idKeycloak);

    Optional<UsuarioSistema> findByUsername(String username);

    @Query("""
    SELECT a
    FROM Aplicacion a
    JOIN APLICACION_ROL_KEYCLOAK r ON a.idAplicacion = r.idAplicacion
    WHERE r.idAplicacionRol IN (
        SELECT rol FROM tabla_roles_keycloak WHERE sub = ?1
    )
""")
    List<Aplicacion> findAplicacionesAutorizadas(Long idUsuario);

}

