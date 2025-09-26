package com.azocar.api.curso_apis_rest.controller;

import com.azocar.api.curso_apis_rest.entity.Message;
import org.springframework.boot.autoconfigure.http.HttpMessageConverters;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/messages")
public class MessageController {

    private List<Message> mensajes = new ArrayList<>();

    public MessageController(HttpMessageConverters messageConverters){
        mensajes.add(new Message(1, "hi" ));
        mensajes.add(new Message(2, "bye" ));
    }

    @GetMapping
    public List<Message> obtenerMensajes(){
       return mensajes;
    }

    @GetMapping("/{id}")
    public Message obtenerMensajePorId(@PathVariable int id){
//        for (Message elemento : mensajes) {
//            if (elemento.getId() == id){
//                return elemento;
//            }
//        }
//        return null;

        Optional<Message> message = mensajes.stream()
                .filter(m -> m.getId() == id)
                .findFirst();
        return message.orElse(null);
    }

    @PostMapping
    public Message crearMensaje(@RequestBody Message mensaje){
        mensajes.add(mensaje);
        return mensaje;
    }

    @DeleteMapping("/{id}")
    public void eliminarMensaje(@PathVariable int id){
        mensajes.removeIf(m -> m.getId() == id);

    }
}
