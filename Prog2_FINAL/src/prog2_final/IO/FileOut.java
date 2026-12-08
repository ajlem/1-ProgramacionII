package prog2_final.IO;

import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.util.logging.Level;
import java.util.logging.Logger;
import prog2_final.utils.Partida;

public class FileOut { //Clase encargada de escribir el archivo de partidas
    private FileOutputStream fos;
    private ObjectOutputStream o;
    private String nom; //nom fitxer

    public FileOut(String n){ //Inicialización de la clase con el nombre de fichero por parámetro
        nom = n;
    }
    
    public void open() { //Abre el fichero
        try {
            fos = new FileOutputStream(nom);
            o = new ObjectOutputStream(fos);
        } catch (FileNotFoundException ex) {
            Logger.getLogger(FileIn.class.getName()).log(Level.SEVERE, null, ex);
        } catch (IOException ex) {
            Logger.getLogger(FileIn.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
    public void writePartida(Partida partida){ //Escribe un objeto Partida (parámetro) en el fichero
        try {
            System.out.println(partida);
            o.writeObject(partida);
        } catch (IOException ex) {
            Logger.getLogger(FileOut.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
    public void writePartidas(Partida[] partidas){ //writePartida, pero con cada Partida de un array
        //for(int i=0;i<partidas.length;i++){System.out.println("y");}
        try {
            for(int i=0;i<partidas.length;i++){
                o.writeObject(partidas[i]);
            }
        } catch (IOException ex) {
            Logger.getLogger(FileOut.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
    public void close() { //Cierra el fichero, añadiendo finalmente un CENTINELA
        try {
            o.writeObject(Partida.CENTINELA);
            o.close();
        } catch (IOException ex) {
            Logger.getLogger(FileIn.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
}
