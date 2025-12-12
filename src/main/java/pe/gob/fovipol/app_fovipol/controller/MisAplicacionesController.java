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

        // 1. Obtener el "sub" de Keycloak
        String sub = request.getUserPrincipal().getName();


        UsuarioSistema usuario = userService.findByKeycloakId(sub);


        return aplicacionRepo.findAplicacionesAutorizadas(usuario.getIdUsuario());
    }
}
