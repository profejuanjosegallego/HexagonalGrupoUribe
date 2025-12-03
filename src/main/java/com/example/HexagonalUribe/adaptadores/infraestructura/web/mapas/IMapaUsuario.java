package com.example.HexagonalUribe.adaptadores.infraestructura.web.mapas;

import com.example.HexagonalUribe.adaptadores.infraestructura.web.dto.UsuarioPeticionDTO;
import com.example.HexagonalUribe.adaptadores.infraestructura.web.dto.UsuarioRespuestaDTO;
import com.example.HexagonalUribe.aplicacion.dominio.modelos.Usuario;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface IMapaUsuario {

    Usuario convertir_DTO_a_modelo(UsuarioPeticionDTO dto);

    UsuarioRespuestaDTO convertir_modelo_a_dto(Usuario usuario);

    List<UsuarioRespuestaDTO> convertir_a_lista_dto(List<Usuario> usuarios);

}
