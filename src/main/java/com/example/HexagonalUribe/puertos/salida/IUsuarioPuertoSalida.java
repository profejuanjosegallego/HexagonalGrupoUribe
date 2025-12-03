package com.example.HexagonalUribe.puertos.salida;

import com.example.HexagonalUribe.aplicacion.dominio.modelos.Usuario;

import java.util.List;

public interface IUsuarioPuertoSalida {

    Usuario save(Usuario usuario);

    List<Usuario> findAll();
}
