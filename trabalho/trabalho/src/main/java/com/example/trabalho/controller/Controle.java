package com.example.trabalho.controller;

import com.example.trabalho.service.Server;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Controle {
    @Autowired
    private Server server;

    @GetMapping("/Ligar")
    public String ligar() {
        return server.ligar();
    }

    @GetMapping("/Desligar")
    public String desligar(){
        return server.desligar();
    }

    @GetMapping("/Aumentarvolume")
    public String Aumentarvolume(){
        return server.Aumentarvolume();
    }

    @GetMapping("/Diminuirvolume")
    public String Diminuirvolume(){
        return server.Diminuirvolume();
    }
    
    @GetMapping("/Mudarcanal")
    public String Mudarcanal(){
        return server.Mudarcanal();
    }

    @GetMapping("/Silenciar")
    public String Silenciar(){
        return server.Silenciar();
    }

    @GetMapping("/Setadireita")
    public String Setadireita(){
        return server.Setadireira();
    }

    @GetMapping("/Setaesquerda")
    public String Setaesquerda(){
        return server.Setaesquerda();
    }

    @GetMapping("/Setacima")
    public String Setacima(){
        return server.Setacima();
    }

    @GetMapping("/Setabaixo")
    public String Setabaixo(){
        return server.Setabaixo();
    }

}