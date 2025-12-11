package pe.gob.fovipol.app_fovipol.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

import java.util.Date;

@Entity
@Table(name = "USUARIO_SISTEMA")
@Data
public class UsuarioSistema {

    @Id
    @Column(name = "ID_USUARIO")
    private Long idUsuario;

    @Column(name = "ID_KEYCLOAK")
    private String idKeycloak;

    @Column(name = "USERNAME")
    private String username;

    @Column(name = "NOMBRES")
    private String nombres;

    @Column(name = "APELLIDO_PATERNO")
    private String apellidoPaterno;

    @Column(name = "APELLIDO_MATERNO")
    private String apellidoMaterno;

    @Column(name = "CODIGO_USUARIO")
    private String codigoUsuario;

    @Column(name = "CARGO")
    private String cargo;

    @Column(name = "EMAIL")
    private String email;

    @Column(name = "FOTO_URL")
    private String fotoUrl;

    @Column(name = "ESTADO")
    private String estado;

    @Column(name = "FECHA_ALTA")
    private Date fechaAlta;

    @Column(name = "FECHA_BAJA")
    private Date fechaBaja;
}

