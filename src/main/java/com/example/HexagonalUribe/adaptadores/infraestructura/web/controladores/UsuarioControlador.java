package com.example.HexagonalUribe.adaptadores.infraestructura.web.controladores;

import com.example.HexagonalUribe.adaptadores.infraestructura.web.dto.UsuarioPeticionDTO;
import com.example.HexagonalUribe.adaptadores.infraestructura.web.dto.UsuarioRespuestaDTO;
import com.example.HexagonalUribe.adaptadores.infraestructura.web.mapas.IMapaUsuario;
import com.example.HexagonalUribe.aplicacion.dominio.modelos.Usuario;
import com.example.HexagonalUribe.puertos.entrada.IUsuarioPuertoEntrada;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/usuarios")
@Tag(name="Controlador para operaciones en la tabla usuarios (hexagonal)")
public class UsuarioControlador {

    @Autowired
    IMapaUsuario mapa;

    @Autowired
    IUsuarioPuertoEntrada serviciosOfrecidos;


    @Operation(summary = "Crear un usuario en la BD")
    @PostMapping(produces = "application/json", consumes = "application/json")
    public ResponseEntity<UsuarioRespuestaDTO> guardar(@RequestBody UsuarioPeticionDTO datos) {
        Usuario usuario = mapa.convertir_DTO_a_modelo(datos);
        Usuario creado = serviciosOfrecidos.crearUsuario(usuario);
        UsuarioRespuestaDTO respuesta = mapa.convertir_modelo_a_dto(creado);
        return ResponseEntity.status(HttpStatus.CREATED).body(respuesta);
    }

    @Operation(summary = "Listar todos los usuarios guardados en la BD")
    @GetMapping(produces = "application/json")
    public ResponseEntity<List<UsuarioRespuestaDTO>> listar() {
        List<Usuario> usuarios = serviciosOfrecidos.listarUsuarios();
        List<UsuarioRespuestaDTO> respuesta = mapa.convertir_a_lista_dto(usuarios);
        return ResponseEntity.ok(respuesta);
    }



}
