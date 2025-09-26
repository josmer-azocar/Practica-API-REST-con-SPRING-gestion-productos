package com.azocar.api.curso_apis_rest.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/micontroller/saludo")
public class SaludoController {

    @GetMapping
    public String Saludo(){
        return "Hola";
    }
}
