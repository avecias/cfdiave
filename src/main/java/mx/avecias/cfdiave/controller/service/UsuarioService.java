/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mx.avecias.cfdiave.controller.service;

import mx.avecias.cfdiave.model.dto.Usuario;
import org.springframework.stereotype.Service;

/**
 *
 * @author aveci
 */
@Service
public class UsuarioService {
 
    public Usuario buscarUsuario(Integer id){
        Usuario usuario = new Usuario();
        usuario.setIdUsuario(id);
        return usuario;
    }
}
