
package prog2_final.utils;

import java.io.Serializable;
import java.time.LocalDateTime;

public class Partida implements Serializable {
    private String playerName; //Nombre jugador
    private int puntos;
    private LocalDateTime fComienzo; //Fecha comienzo
    
    private boolean centinela = false;
    public static final Partida CENTINELA = new Partida(true);
    
    public Partida(boolean cent){
        centinela = cent;
    }
    
    public Partida(String name,int puntosEfect){
        playerName = name;
        fComienzo = LocalDateTime.now();  
        puntos = puntosEfect;
    }
    
    public void setPuntos(int p){
        puntos = p;
    }
    
    public boolean esCentinela(){
        return centinela;
    }
    
    public String getNombre(){
        return playerName;
    }
    
    public LocalDateTime getFecha(){
        return fComienzo;
    }
    
    public int getPuntos(){
        return puntos;
    }
}
