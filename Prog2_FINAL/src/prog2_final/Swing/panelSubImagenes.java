/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package prog2_final.Swing;

import java.awt.Dimension;
import java.awt.Graphics2D;
import java.awt.GridLayout;
import java.awt.Image;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.Random;
import javax.imageio.ImageIO;
import javax.swing.ImageIcon;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import prog2_final.utils.CambioImagenesEv;

/**
 *
 * @author User
 */
public class panelSubImagenes extends JPanel {
    private SubImagen[] subImagenes;
    private BufferedImage aEscala;
    private ImageIcon imgIconEscala;
    
    public panelSubImagenes(int width, int height, int filas, int columnas, String carpeta,CambioImagenesEv listener) throws NoHiHaImatges {
        BufferedImage toResize = randomImg(carpeta);
        if(toResize == null){throw new NoHiHaImatges();}
        //System.out.println("??? "+noIMG);
        ImageIcon[] iconosBotones = genIconos(width,height,filas,columnas,toResize);
        setLayout(new GridLayout(filas, columnas, 2, 2));
        subImagenes = new SubImagen[filas*columnas];
        for (int i = 0; i < filas*columnas; i++) {
            subImagenes[i] = new SubImagen(i, iconosBotones[i],listener);
            add(subImagenes[i]);
        }
        setPreferredSize(new Dimension(iconosBotones[0].getIconWidth()*columnas, iconosBotones[0].getIconHeight()*filas));
        randomizar();
        listener.setBotones(subImagenes);
    }
    
    private void randomizar(){ //Cambiar posiciones subimagenes
        Random rand = new Random();
        for (int i = 0; i < subImagenes.length; i++) {
                int indiceRandom = rand.nextInt(subImagenes.length);
                subImagenes[i].swapIcon(subImagenes[indiceRandom]);
        }
        
        boolean randomizadoBien = false;
        for (int i = 0; i < subImagenes.length && !randomizadoBien; i++) { 
        //En caso especialmente de puzzles pequeños (p.ej 2*2) cabe la diminuta posibilidad de que el random haya dado exactamente las mismas posiciones que las originales
        //En ese caso, comprobamos que haya al menos una SubImagen con un id diferente a su original     
            if(!subImagenes[i].compId()){randomizadoBien = true;}
        }
        if(!randomizadoBien){randomizar(); System.out.println("Mal randomizado, volvemos a intentar.");} //Si no está bien randomizado lo intentamos de nuevo
    }
    
    private BufferedImage randomImg(String folder) { //
        File carpeta = new File(folder);
        File[] arxius = carpeta.listFiles((dir, name) -> (name.toLowerCase().endsWith(".jpg") || name.toLowerCase().endsWith(".png")) || name.toLowerCase().endsWith(".gif"));

        if (arxius != null && arxius.length > 0) {
            try {
                int randomIndex = (int) (Math.random() * arxius.length);
                File randomFile = arxius[randomIndex];
                return ImageIO.read(randomFile);
            } catch (IOException ex) {
            }
        }
        return null;
    }
    
    private ImageIcon[] genIconos(int width, int height, int filas, int columnas,BufferedImage img){
        ImageIcon[] imageIcons = new ImageIcon[filas*columnas];
        BufferedImage imgOriginal = img;
        
        int originalW = imgOriginal.getWidth();
        int originalH = imgOriginal.getHeight();
        int nuevoW = originalW;
        int nuevoH = originalH;

        if (originalW > width || originalH > height) { //Modifica tamaño imagen para ajustarlo, MANTENIENDO LA RELACIÓN DE ASPECTO ORIGINAL (es decir, que no se deforme)
            double ratioHORIZONTAL = (double) width / originalW;
            double ratioVERTICAL = (double) height / originalH;

            double relAspecto = Math.min(ratioHORIZONTAL, ratioVERTICAL); //Caluclamos relacion de aspecto
            nuevoW = (int) (originalW * relAspecto);
            nuevoH = (int) (originalH * relAspecto);
        }
        
        // Create a new image with the desired dimensions
        Image escalada1 = imgOriginal.getScaledInstance(nuevoW, nuevoH, Image.SCALE_SMOOTH);
        BufferedImage escalada2 = new BufferedImage(nuevoW, nuevoH, BufferedImage.TYPE_INT_RGB);
        // "Dibujar" imagen escalada como BufferedImage
        Graphics2D graphics = escalada2.createGraphics();
        graphics.drawImage(escalada1, 0, 0, null);
        graphics.dispose();
        aEscala = escalada2;
        imgIconEscala = new ImageIcon(aEscala);

        // Tamaño de cada trozo
        int trozoWidth = aEscala.getWidth() / columnas; 
        int trozoHeigth = aEscala.getHeight() / filas; 
        int count = 0; 
        for (int y = 0; y < filas; y++) {
            for (int x = 0; x < columnas; x++) {
                int iX = x * trozoWidth;
                int iY = y * trozoHeigth;
                // Crear trozo de imagen y hacerla imageicon para luego ponerlo en la SubImagen
                BufferedImage trozo = aEscala.getSubimage(iX, iY, trozoWidth, trozoHeigth);
                imageIcons[count] = new ImageIcon(trozo);
                count++;
            }
        }

        return imageIcons;
    }
    
    public BufferedImage retornarImagen(){ //Retorna imagen escalada
        return aEscala;
    }
    
    public ImageIcon retonarImagenIcon(){
        return imgIconEscala;
    }

    
    public class NoHiHaImatges extends Exception{
        public NoHiHaImatges(){
            super("ERROR: No hi ha imatges vàlides al directori o no existeix.");
            this.setStackTrace(new StackTraceElement[0]);
            errorDialog();
        }
        private void errorDialog(){
            JOptionPane.showMessageDialog(null, "ERROR: No hi ha imatges vàlides al directori o no existeix. FORMATS ACCEPTATS: .jpg, .png i .gif");
        }
    }
}

