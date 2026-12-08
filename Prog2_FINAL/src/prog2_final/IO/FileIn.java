package prog2_final.IO;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.util.logging.Level;
import java.util.logging.Logger;
import prog2_final.utils.Partida;

public class FileIn { //Clase encargada de abrir el fichero de partidas
    private FileInputStream fis;
    private ObjectInputStream f;
    private String nom; //nom fitxer

    public FileIn(String n){ //Inicialización de la clase con el nombre de fichero por parámetro
        nom = n;
    }
    
    public void open() throws Exception{ //Abre el fichero
        fis = new FileInputStream(nom);
        f = new ObjectInputStream(fis);
    }
    
    public Partida[] returnAllPartidas(){ //Devuelve un array Partida[] con todas las partidas del fichero
        Partida[] partidas = new Partida[0];
        try {
            Partida a = (Partida) f.readObject();
            while (!a.esCentinela()) {
                Partida[] temp = new Partida[partidas.length+1];
                for(int i=0;i<partidas.length;i++){ //arraycopy
                    temp[i] = partidas[i];
                }
                temp[partidas.length] = a;
                partidas = temp;
                a = (Partida) f.readObject();
            }
        } catch (IOException ex) {
            Logger.getLogger(FileIn.class.getName()).log(Level.SEVERE, null, ex);
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(FileIn.class.getName()).log(Level.SEVERE, null, ex);
        }
        return partidas;
    }
    
    public Partida[] returnAllPartidas(String jugadorEspecifico){ //Devuelve un array Partida[] con todas las partidas del fichero, que coincidan con un nombre de jugador concreto
        Partida[] partidas = new Partida[0];
        try {
            Partida a = (Partida) f.readObject();
            while (!a.esCentinela()) {
                if(a.getNombre().equals(jugadorEspecifico)){ //La unica diferencia con el otro es que añadimos este if
                    Partida[] temp = new Partida[partidas.length+1];
                    for(int i=0;i<partidas.length;i++){ //arraycopy
                        temp[i] = partidas[i];
                    }
                    temp[partidas.length] = a;
                    partidas = temp;
                }
                a = (Partida) f.readObject();
            }
        } catch (IOException ex) {
            Logger.getLogger(FileIn.class.getName()).log(Level.SEVERE, null, ex);
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(FileIn.class.getName()).log(Level.SEVERE, null, ex);
        }
        return partidas;
    }

    public void close() { //Cierra el fichero
        try {
            f.close();
        } catch (IOException ex) {
            Logger.getLogger(FileIn.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
}
