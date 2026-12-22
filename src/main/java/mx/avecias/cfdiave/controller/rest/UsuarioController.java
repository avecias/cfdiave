/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mx.avecias.cfdiave.controller.rest;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import mx.avecias.cfdiave.controller.service.UsuarioService;
import mx.avecias.cfdiave.model.dto.Usuario;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

/**
 *
 * @author aveci
 */
@RestController
@RequestMapping(value = "/usuario")
public class UsuarioController {

    UsuarioService usuarioService = new UsuarioService();

    @RequestMapping(value = "/get/{idUsuario}", method = RequestMethod.GET)
    public ResponseEntity<Usuario> getOneById(@PathVariable int idUsuario, HttpServletRequest re, HttpServletResponse rp) {
        Usuario usuario = null;
        try {
            usuario = usuarioService.buscarUsuario(idUsuario);
        } catch (Exception ex) {
            ex.toString();
        }
        return ResponseEntity.ok(usuario);
    }
}
