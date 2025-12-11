package pe.gob.fovipol.app_fovipol.controller;

import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import pe.gob.fovipol.app_fovipol.entity.Aplicacion;
import pe.gob.fovipol.app_fovipol.entity.UsuarioSistema;
import pe.gob.fovipol.app_fovipol.repository.AplicacionRepository;
import pe.gob.fovipol.app_fovipol.service.UsuarioSistemaService;

import java.util.List;

@RestController
@RequestMapping("/api/mis-apps")
@RequiredArgsConstructor
public class MisAplicacionesController {

    private final UsuarioSistemaService userService;
    private final AplicacionRepository aplicacionRepo;

    @GetMapping
    public List<Aplicacion> listarMisAplicaciones(HttpServletRequest request) {

        // "sub" de Keycloak (ID del usuario en el realm)
        String sub = request.getUserPrincipal().getName();

        // Buscar en nuestra BD el usuario ligado a ese Keycloak ID
        UsuarioSistema usuario = userService.findByKeycloakId(sub);

        // Por ahora, devuelve todas las apps activas/visibles.
        // Más adelante filtraremos por roles, categorías, favoritos, etc.
        return aplicacionRepo.findAplicacionesAutorizadas(usuario.getIdUsuario());
    }
}
