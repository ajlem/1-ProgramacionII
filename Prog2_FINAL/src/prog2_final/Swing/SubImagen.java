/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package prog2_final.Swing;

import java.awt.Color;
import java.awt.Dimension;
import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import prog2_final.utils.CambioImagenesEv;

/**
 *
 * @author User
 */
public class SubImagen extends JLabel {
    private int id; //Id que puede variar según el icono actual
    private int oID; //id Original, se establece en el constructor y no se vuelve a tocar
    private ImageIcon imageIcon;

    public SubImagen(int id, ImageIcon imageIcon, CambioImagenesEv eventoCambio) {
        this.id = id;
        oID = id;
        this.imageIcon = imageIcon;
        setIcon(imageIcon);
        setBorder(BorderFactory.createLineBorder(Color.WHITE, 2));
        addMouseListener(eventoCambio);
        //System.out.println("icon: "+imageIcon.getIconWidth()+", "+imageIcon.getIconHeight());
        setPreferredSize(new Dimension(imageIcon.getIconWidth(), imageIcon.getIconHeight()));
    }

    public int getId() {
        return id;
    }

    public boolean compId(){ //Compara id actual con original
        return id == oID;
    }

    public void changeBorder(boolean red){
        if(red){
            setBorder(BorderFactory.createLineBorder(Color.RED, 2));
        }
        else{
            setBorder(BorderFactory.createLineBorder(Color.WHITE, 2));
        }
    }

    public void swapIcon(SubImagen otherButton) { //Cambiar icono con otra SubImagen (esto implica cambiar su id)
        ImageIcon tempIcon = this.imageIcon;
        this.imageIcon = otherButton.imageIcon;
        otherButton.imageIcon = tempIcon;

        setIcon(this.imageIcon);
        otherButton.setIcon(otherButton.imageIcon);
        int otherId = otherButton.id;
        otherButton.id = id;
        id = otherId;
    }
    
    /*public void changeIcon(int newId, ImageIcon newIcon){
        
    }*/
}
