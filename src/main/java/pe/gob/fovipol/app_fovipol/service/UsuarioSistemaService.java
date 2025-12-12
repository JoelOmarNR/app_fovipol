package pe.gob.fovipol.app_fovipol.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import pe.gob.fovipol.app_fovipol.entity.UsuarioSistema;
import pe.gob.fovipol.app_fovipol.repository.UsuarioSistemaRepository;

@Service
@RequiredArgsConstructor
public class UsuarioSistemaService {

    private final UsuarioSistemaRepository repo;

    public UsuarioSistema findByKeycloakId(String sub) {
        return repo.findByIdKeycloak(sub)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
    }
}




