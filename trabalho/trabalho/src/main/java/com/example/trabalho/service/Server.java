package com.example.trabalho.service;

import org.springframework.stereotype.Service;

@Service
public class Server {
    public String ligar() {
        return "Ligando";
    }

    public String desligar(){
        return "Desligando";
    }

    public String Aumentarvolume(){
        return "Volume aumentado";
    }

    public String Diminuirvolume(){
        return "Volume diminuido";
    }

    public String Mudarcanal(){
        return "Canal mudado";
    }

    public String Silenciar(){
        return "Silenciado";
    }
    
    public String Setadireira(){
        return "Foi para a direita";
    }

    public String Setaesquerda(){
        return "Foi para a esquerda";
    }
    
    public String Setacima(){
        return "Foi para cima";
    }

    public String Setabaixo(){
        return "Foi para baixo";
    }
}