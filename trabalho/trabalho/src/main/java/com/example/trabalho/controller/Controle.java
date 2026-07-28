package com.example.trabalho.controller;

import com.example.trabalho.service.Server;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Controle {

    @Autowired
    private Server server;

    @GetMapping("/ligar")
    public String ligar() {
        return server.ligar();
    }

    @GetMapping("/desligar")
    public String desligar(){
        return server.desligar();
    }

    @GetMapping("/aumentar/volume")
    public String aumentarVolume(){
        return server.Aumentarvolume();
    }

    @GetMapping("/diminuir/volume")
    public String diminuirVolume(){
        return server.Diminuirvolume();
    }
    
    @GetMapping("/mudarcanal")
    public String Mudarcanal(){
        return server.Mudarcanal();
    }

    @GetMapping("/silenciar")
    public String Silenciar(){
        return server.Silenciar();
    }

    @GetMapping("/setadireita")
    public String Setadireita(){
        return server.Setadireira();
    }

    @GetMapping("/setaesquerda")
    public String Setaesquerda(){
        return server.Setaesquerda();
    }

    @GetMapping("/setacima")
    public String Setacima(){
        return server.Setacima();
    }

    @GetMapping("/setabaixo")
    public String Setabaixo(){
        return server.Setabaixo();
    }

}