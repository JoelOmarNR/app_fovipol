package pe.gob.fovipol.app_fovipol.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import pe.gob.fovipol.app_fovipol.entity.Aplicacion;
import pe.gob.fovipol.app_fovipol.entity.UsuarioSistema;

import java.util.List;
import java.util.Optional;

@Repository
public interface UsuarioSistemaRepository extends JpaRepository<UsuarioSistema, Long> {

    Optional<UsuarioSistema> findByIdKeycloak(String idKeycloak);
}




