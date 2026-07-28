package com.example.trabalho.service;

import org.springframework.stereotype.Service;

@Service
public class Server {

    private int volume = 0;

    public String ligar() {
        return "Ligando";
    }

    public String desligar(){
        return "Desligando";
    }

    public String Aumentarvolume(){
        return controleVolume(1);
    }

    public String Diminuirvolume(){
        return controleVolume(0);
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

    private String controleVolume(int acao){
        if(acao == 1){
            this.volume++;
            return "Você aumentou o volume em " + this.volume;
        }else{
            if(this.volume == 0){
                return "O volume já esta no minimo: " + this.volume;
            }
            this.volume--;
            return "Você diminuiu o volume em " + this.volume;
        }
        
    }

}