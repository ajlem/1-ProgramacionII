
package prog2_final.Swing;
import java.awt.Color;
import java.awt.Dimension;
import javax.swing.JProgressBar;

public class BarraTemporal extends JProgressBar {
    
    private int valorMinimo=0;
    private int valorMaximo=100;
    private final int ANCHO_BARRA=40;

    public  BarraTemporal(int dimension) {
        super();

        setMinimum(valorMinimo);
        setMaximum(valorMaximo);

        setValue(0);

        setStringPainted(true);

        setPreferredSize(new Dimension(dimension,ANCHO_BARRA));

        setForeground(Color.RED);
        setBackground(Color.YELLOW);
    }

    public int getValorMaximo() {
        return valorMaximo;
    }

    public void setValorMaximo(int valor) {
        valorMaximo=valor;
        setMaximum(valorMaximo);
    }

    public int getValorMinimo() {
        return valorMinimo;
    }

    public void setValorMinimo(int valor) {
        valorMinimo=valor;
        setMinimum(valorMinimo);
    }

    public void setValorBarraTemporal(int valor) {
        setValue(valor);
    }

    public int getValorBarraTemporal() {
        return getValue();
    }
    
}
