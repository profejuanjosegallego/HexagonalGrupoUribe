package com.example.HexagonalUribe.puertos.entrada;

import com.example.HexagonalUribe.aplicacion.dominio.modelos.Usuario;

import java.util.List;

public interface IUsuarioPuertoEntrada {

    Usuario crearUsuario(Usuario usuario);

    List<Usuario> listarUsuarios();

}
