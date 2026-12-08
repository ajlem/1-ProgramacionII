package prog2_final;

import java.awt.Dimension;
import java.awt.Toolkit;
import prog2_final.Swing.MainWindow;

/**
 *
 * @author ajaum
 */
public class Prog2_FINAL {
    
        
    public static void main(String[] args) {
        int width = 750; //Width del panelVisualizaciones
        int height = 550; //Height del panelVisualizaciones
        
        //Por si acaso la pantalla es más pequeña que width*height
        /*Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        double maxWidth = screenSize.getWidth();
        double maxHeight = screenSize.getHeight();
        System.out.println("La pantalla del ordenador es:"+maxWidth+"x"+maxHeight);
        if(width > maxWidth*0.74){width=(int) (maxWidth*0.7);}
        if(height > maxHeight*0.8){height=(int) (maxHeight*0.7);}*/
        
        //Crear ventana
        MainWindow ventana = new MainWindow(width,height);
        ventana.setVisible(true);
    }
}
