/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mx.avecias.cfdiave.controller.advice;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

/**
 *
 * @author aveci
 */
@ControllerAdvice
public class Handler {

    @ExceptionHandler(NumberFormatException.class)
    public ResponseEntity<String> handlerNumber(NumberFormatException nfe) {
        return new ResponseEntity<>("Error en el formato de numero: " + nfe.getMessage(), HttpStatus.BAD_REQUEST);
    }
}
