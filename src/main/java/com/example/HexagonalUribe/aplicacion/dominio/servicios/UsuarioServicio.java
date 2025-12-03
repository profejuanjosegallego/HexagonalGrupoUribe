package com.example.HexagonalUribe.aplicacion.dominio.servicios;


import com.example.HexagonalUribe.adaptadores.infraestructura.persistencia.repositorios.IUsuarioRepositorio;
import com.example.HexagonalUribe.aplicacion.dominio.modelos.Usuario;
import com.example.HexagonalUribe.puertos.entrada.IUsuarioPuertoEntrada;
import com.example.HexagonalUribe.puertos.salida.IUsuarioPuertoSalida;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UsuarioServicio implements IUsuarioPuertoEntrada {

    @Autowired
    private IUsuarioPuertoSalida repositorio;

    @Override
    public Usuario crearUsuario(Usuario datosUsuario) {
        Usuario usuarioGuardado = repositorio.save(datosUsuario);
        return usuarioGuardado;
    }

    @Override
    public List<Usuario> listarUsuarios() {
        return repositorio.findAll();
    }


}
