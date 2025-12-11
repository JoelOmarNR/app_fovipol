package pe.gob.fovipol.app_fovipol.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Table(name = "APLICACION")
@Data
public class Aplicacion {

    @Id
    @Column(name = "ID_APLICACION")
    private Long idAplicacion;

    @Column(name = "CODIGO", nullable = false, length = 20)
    private String codigo;

    @Column(name = "NOMBRE", nullable = false, length = 150)
    private String nombre;

    @Column(name = "DESCRIPCION_CORTA", length = 255)
    private String descripcionCorta;

    // Si en Oracle es CLOB funciona como String
    @Lob
    @Column(name = "DESCRIPCION_LARGA")
    private String descripcionLarga;

    // Por ahora lo dejamos como simple ID, luego podemos mapear la relación
    @Column(name = "ID_CATEGORIA")
    private Long idCategoria;

    @Column(name = "VERSION", length = 20)
    private String version;

    @Column(name = "URL_APP", length = 255)
    private String urlApp;

    @Column(name = "ICONO_CODIGO", length = 100)
    private String iconoCodigo;

    @Column(name = "COLOR_PRINCIPAL", length = 20)
    private String colorPrincipal;

    // En BD es CHAR(1): 'S' / 'N' – aquí lo dejamos como String
    @Column(name = "ES_INTERNA", length = 1)
    private String esInterna;

    @Column(name = "ESTADO", length = 20)
    private String estado;

    @Column(name = "ES_VISIBLE_DEFECTO", length = 1)
    private String esVisibleDefecto;

    @Column(name = "ORDEN")
    private Integer orden;

    @Column(name = "FECHA_CREACION")
    private LocalDateTime fechaCreacion;

    @Column(name = "FECHA_ACTUALIZACION")
    private LocalDateTime fechaActualizacion;
}
