/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package prog2_final.utils;

import prog2_final.Swing.MainWindow;
import prog2_final.Swing.SubImagen;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

/**
 *
 * @author User
 */
public class CambioImagenesEv extends MouseAdapter {
    private SubImagen previousButton;
    private SubImagen[] subImagenes;
    private MainWindow ventanaRetorno;

    public CambioImagenesEv(MainWindow main){
        ventanaRetorno = main;
    }
    
    public void setBotones(SubImagen[] subImagenes){
        this.subImagenes = subImagenes;
    }
    
    @Override
    public void mouseClicked(MouseEvent e) { //Las subimagenes activan esto cada vez que son pulsadas
        SubImagen currentButton = (SubImagen) e.getSource();
        //System.out.println("Click en SubImagen");

        if (previousButton != null) {
            previousButton.changeBorder(false);
            previousButton.swapIcon(currentButton);
            comprobarOrdenados();
            previousButton = null;
        } else {
            currentButton.changeBorder(true);
            previousButton = currentButton;
        }
    }

    private void comprobarOrdenados() {
        boolean enOrden = true;
        for (int i = 0; i < subImagenes.length; i++) {
            if (!subImagenes[i].compId()) {
                enOrden = false;
                break;
            }
        }

        if (enOrden) {
            System.out.println("TERMINADO : TODO EN ORDEN");
            ventanaRetorno.partidaFin(true); //Retornamos a la ventana principal para terminar la partida, victoriosos
        } else {
//            System.out.println("Intercmabio realizado, aún no en orden todas las piezas.");
        }
    }
}
