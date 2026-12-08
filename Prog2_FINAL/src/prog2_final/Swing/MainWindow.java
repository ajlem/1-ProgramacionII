package prog2_final.Swing;

import prog2_final.IO.FileIn;
import prog2_final.IO.FileOut;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Container;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.GridLayout;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.time.format.DateTimeFormatter;
import javax.imageio.ImageIO;
import javax.swing.*;
import prog2_final.utils.CambioImagenesEv;
import prog2_final.utils.Partida;

/**
 *
 * @author ajaum
 */
public class MainWindow extends JFrame {
    private String dirStr = "imatges";
    private String partidasFile = "resultados.dat";
    private Partida partidaActual;
    private String jugadorSelectivo = "";
    private boolean enJuego = false;
    
    /* COMPONENTES SWING DE ACUERDO CON LO ESPECIFICADO EN EL ENUNCIADO */
    Container panelContenidos;
    JMenuBar barraMenu;
    JMenu menu;
    JLabel imagenUIB;
    JMenuItem nuevaPartidaMenu, clasificacionMenu, historialMenu, cambiarDirectorioMenu, salirMenu;
    
    JToolBar iconosMenu;
    JButton nuevaPartidaIcono, clasificacionIcono, historialIcono, cambiarDirectorioIcono, salirIcono;
    
    JSplitPane separador1; ////////////////////////////////////////////////// Entre iconosMenu y panelBotones+panelVisualizaciones
    
    JPanel panelBotones;
    JButton nuevaPartidaBoton, clasificacionBoton, historialBoton, salirBoton, botonContinuar; 
    
    JSplitPane separador2; /////////////////////////////////////////////////// Entre panelBotones y panelVisualizaciones
    
    JPanel panelVisualizaciones;
    JPanel panelStandby; //Contendrá la imagen de la UIB
    JPanel panelPartida; //Contendrá la imagen puzle dividida en trozos
    JPanel panelHistorial; //Contendrá el historial de partidas
    
    JPanel panelImagenSolucion; //Contendrá la imagen puzle pero completada ("solución")
    private JLabel imagenSolucion;
    BarraTemporal barraTemporal;
    JTextArea areaVisualizacionResultados;
    JPanel panelImagenes;
    
   // BufferedImage imgSol;
    
    JSplitPane separador3; ///////////////////////////////////////////////////// Debajo de panelBotones+panelVisualizaciones
    JScrollPane scrollPane;
    
    private int FACTOR_REAL = 50; //A menor valor aquí, más rápido va el cronometro
    private int FACTOR_VELOCIDAD/*=100*/;
    private int VELOCIDAD/*=DIMENSION_BARRA/FACTOR_VELOCIDAD*/;
    private Timer cronometro;
    Partida partida;
    
    private int panelWidth = 750;
    private int panelHeight= 550;
    
    public MainWindow(int wi,int he){
        panelWidth = wi;
        panelHeight = he;
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        panelContenidos = getContentPane(); //Establecemos el Panel contenidos
        inicializacion();
    }
    
    /* -------------------------------------------------- */
    private BufferedImage loadImagen(String path) {
        try {
            return ImageIO.read(new File(path));
        } catch (IOException e) {
            e.printStackTrace();
        }
        return null;
    }
    /* -------------------------------------------------- */
    
    private void inicializacion(){
        //Inicialización del desplegable "MENU" de arriba
        barraMenu = new JMenuBar();
        barraMenu.setBackground(Color.BLACK);
        menu = new JMenu("MENÚ");
        menu.setForeground(Color.WHITE);
        menu.setBackground(Color.DARK_GRAY);
        nuevaPartidaMenu = new JMenuItem("NUEVA PARTIDA");
        clasificacionMenu = new JMenuItem("HISTORIAL GENERAL");
        historialMenu = new JMenuItem("HISTORIAL SELECTIVO");
        cambiarDirectorioMenu = new JMenuItem("CAMBIAR DIRECTORIO DE IMÁGENES");
        salirMenu = new JMenuItem("SALIR");
        
        //Menu superior con iconos
        iconosMenu = new JToolBar();
        iconosMenu.setFloatable( false);
        iconosMenu.setBackground(Color.BLACK);
        nuevaPartidaIcono = new JButton(new ImageIcon("iconos/iconoNuevaPartida.jpg"));
        clasificacionIcono = new JButton(new ImageIcon("iconos/iconoHistorialGeneral.jpg"));
        historialIcono = new JButton(new ImageIcon("iconos/iconoHistorialSelectivo.jpg"));
        cambiarDirectorioIcono = new JButton(new ImageIcon("iconos/iconoCambiarDIrectorio.jpg"));
        salirIcono = new JButton(new ImageIcon("iconos/iconoSalir.jpg"));
        nuevaPartidaIcono.setBackground(Color.BLACK);
        clasificacionIcono.setBackground(Color.BLACK);
        historialIcono.setBackground(Color.BLACK);
        cambiarDirectorioIcono.setBackground(Color.BLACK);
        salirIcono.setBackground(Color.BLACK);
        iconosMenu.add(nuevaPartidaIcono);
        iconosMenu.add(clasificacionIcono);
        iconosMenu.add(historialIcono);
        iconosMenu.add(cambiarDirectorioIcono);
        iconosMenu.add(salirIcono);

        //Añadimos el primer separador
        separador1 = new JSplitPane(JSplitPane.VERTICAL_SPLIT, iconosMenu, panelBotones);

        panelBotones = new JPanel();
        nuevaPartidaBoton = new JButton("NUEVA PARTIDA");
        clasificacionBoton = new JButton("CLASIFICACIÓN GENERAL");
        historialBoton = new JButton("HISTORIAL");
        salirBoton = new JButton("SALIR");
        
        //Color blanco texto botones
        nuevaPartidaBoton.setForeground(Color.WHITE);
        clasificacionBoton.setForeground(Color.WHITE);
        historialBoton.setForeground(Color.WHITE);
        salirBoton.setForeground(Color.WHITE);
        
        //Fondo negro botones
        nuevaPartidaBoton.setBackground(Color.BLACK);
        clasificacionBoton.setBackground(Color.BLACK);
        historialBoton.setBackground(Color.BLACK);
        salirBoton.setBackground(Color.BLACK);
        
        //Fuente y tamaño texto botones
        nuevaPartidaBoton.setFont(new Font("Arial", Font.BOLD, 14));
        clasificacionBoton.setFont(new Font("Arial", Font.BOLD, 14));
        historialBoton.setFont(new Font("Arial", Font.BOLD, 14));
        salirBoton.setFont(new Font("Arial", Font.BOLD, 14));
        
        //Hacer que el layout sea tipo Grid y añadir botones al panel
        panelBotones.setLayout(new GridLayout(4,1));
        panelBotones.add(nuevaPartidaBoton);
        panelBotones.add(clasificacionBoton);
        panelBotones.add(historialBoton);
        panelBotones.add(salirBoton);

        //Creamos el panelVisualizaciones
        panelVisualizaciones = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) { //paintComponent() se llama cada vez que se cambia el tamaño de la ventana
                super.paintComponent(g);
                if (panelStandby != null) { //Cambiar bounds de panelStandby según tamaño actual de panelVisualizaciones
                    panelStandby.setBounds(0, 0, getWidth(), getHeight());
                }
                if (panelHistorial != null) { //Cambiar bounds de panelHistorial según tamaño actual de panelVisualizaciones
                    panelHistorial.setBounds(0, 0, getWidth(), getHeight());
                }
                if (panelPartida != null) { //Cambiar bounds de panelPartida según tamaño actual de panelVisualizaciones
                    panelPartida.setBounds(0, 0, getWidth(), getHeight());
                }
                if (panelImagenSolucion != null) { //Cambiar bounds de panelImagenSolucion según tamaño actual de panelVisualizaciones
                    panelImagenSolucion.setBounds(0, 0, getWidth(), getHeight());
                }
            }
        };
        panelVisualizaciones.setBackground(Color.BLACK);
        panelVisualizaciones.setPreferredSize(new Dimension(panelWidth, panelHeight));
        panelVisualizaciones.setLayout(new BorderLayout());

        panelStandby = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) { //Haremos que la imagen sea responsiva según el tamaño de panelStandby
                super.paintComponent(g);
                if (panelStandby != null) {
                    BufferedImage imagen = loadImagen("UIB.jpg");
                    if (imagen != null) {
                        Image escalar = imagen.getScaledInstance(getWidth(), getHeight(), Image.SCALE_SMOOTH);
                        imagenUIB.setIcon(new ImageIcon(escalar));
                        //g.drawImage(escalar, 0, 0, null);
                    }
                }
            }
        };
        imagenUIB = new JLabel();
        panelStandby.add(imagenUIB);
        panelStandby.setOpaque(false); //De lo contrario, el panelStandby no puede ser resizeado a menos
        panelStandby.setBounds(0, 0, panelWidth, panelHeight);

        panelVisualizaciones.add(panelStandby);
        
        //Creamos y añadimos el panelPartida
        panelPartida = new JPanel(); 
        panelPartida.setBounds(0, 0, panelWidth, panelHeight);
        panelVisualizaciones.add(panelPartida,BorderLayout.CENTER);
        
        //Ceamos y añadimos el panelHistorial
        panelHistorial = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) { //paintComponent() se llama cada vez que se cambia el tamaño de la ventana
                super.paintComponent(g);
                if (areaVisualizacionResultados != null) { //Cambiar tamaño de areaVisualizacionResultados según tamaño actual de panelHistorial
                    areaVisualizacionResultados.setBounds(0, 0, getWidth(), getHeight());
                }
                if(scrollPane!=null){
                    scrollPane.setBounds(0, 0, getWidth(), getHeight());
                }
            }
        };
        areaVisualizacionResultados = new JTextArea();
        areaVisualizacionResultados.setBounds(0, 0, panelWidth, panelHeight);
        areaVisualizacionResultados.setBackground(Color.WHITE);
     
        /* PARA AÑADIR EL PANELHISTORIAL */
        //MÉTODO SCROLLPANE ////////////////////////////////////////
/*        scrollPane = new JScrollPane(areaVisualizacionResultados,JScrollPane.VERTICAL_SCROLLBAR_ALWAYS,JScrollPane.HORIZONTAL_SCROLLBAR_ALWAYS);
        scrollPane.setBounds(0, 0, panelWidth, panelHeight);
        panelHistorial.add(scrollPane);*/
        
        
        //MÉTODO SIN SCROLLPANE (añadimos areaVisualizacion directamente) ////////////////////////////////////
        panelHistorial.add(areaVisualizacionResultados);
        
        
        //Añadir panelHistorial
        panelVisualizaciones.add(panelHistorial);
        panelHistorial.setVisible(false);
        
        //Creamos el panel de imagen solucion para su uso futuro
        panelImagenSolucion = new JPanel(new BorderLayout());
        imagenSolucion = new JLabel();
        //Boton continuar del panel imagen solucion
        botonContinuar = new JButton("CONTINUAR");
        botonContinuar.setForeground(Color.WHITE);
        botonContinuar.setBackground(Color.BLACK);
        botonContinuar.setFont(new Font("Arial", Font.BOLD, 14));
        botonContinuar.setVisible(true);
        panelImagenSolucion.add(imagenSolucion,BorderLayout.CENTER);
        panelImagenSolucion.add(botonContinuar,BorderLayout.SOUTH);
        panelImagenSolucion.setBounds(0, 0, panelWidth, panelHeight);
        panelVisualizaciones.add(panelImagenSolucion);
        panelImagenSolucion.setVisible(false); 
        
        panelPartida.setVisible(false);

        //Algunos separadores
        separador2 = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, panelBotones, panelVisualizaciones);
        separador2.setEnabled(false); //Para que no se pueda mover
        separador3 = new JSplitPane(JSplitPane.VERTICAL_SPLIT, separador2, null);

        // Añadir componentes a la ventana
        setJMenuBar(barraMenu);
        barraMenu.add(menu);
        menu.add(nuevaPartidaMenu);
        menu.add(clasificacionMenu);
        menu.add(historialMenu);
        menu.add(cambiarDirectorioMenu);
        menu.add(salirMenu);

        //Añadir al contentpane
        panelContenidos.add(separador1, BorderLayout.NORTH);
        panelContenidos.add(separador2, BorderLayout.CENTER);
        panelContenidos.add(separador3, BorderLayout.SOUTH);
        
        //Añadir listeners de los diferentes botones de la interfaz
        afegirListeners();
        
        this.pack();
        System.out.println("La ventana principal es:"+getWidth()+"x"+getHeight());
    }
    
    /* GESTIÓN DE EVENTOS*/
    private void afegirListeners(){ //Añade listeners para los botones laterales, iconos, y desplegables superiores
        /* CREAR PATIDA*/
        ActionListener crearPartida = new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    dialogoCrearPartida();
                } catch (PartidaEnJuego ex) {
                    //Logger.getLogger(MainWindow.class.getName()).log(Level.SEVERE, null, ex);
                }
            }
          };
        nuevaPartidaMenu.addActionListener(crearPartida);
        nuevaPartidaIcono.addActionListener(crearPartida);
        nuevaPartidaBoton.addActionListener(crearPartida);
        
        /* HISTORIAL GENERAL */
        ActionListener histGeneral = new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    histGeneralEv();
                } catch (PartidaEnJuego ex) {
                    //Logger.getLogger(MainWindow.class.getName()).log(Level.SEVERE, null, ex);
                }
            }
          };
        clasificacionMenu.addActionListener(histGeneral);
        clasificacionIcono.addActionListener(histGeneral);
        clasificacionBoton.addActionListener(histGeneral);
        
        /* HISTORIAL SELECTIVO */
        ActionListener historialSelec = new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    histSel();
                } catch (PartidaEnJuego ex) {
                    //Logger.getLogger(MainWindow.class.getName()).log(Level.SEVERE, null, ex);
                }
            }
          };
        historialMenu.addActionListener(historialSelec);
        historialIcono.addActionListener(historialSelec);
        historialBoton.addActionListener(historialSelec);
        
        /* CAMBIAR DIRECTOIRO IMAGENES */
        ActionListener cambioDirEv = new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    selectDir();
                } catch (PartidaEnJuego ex) {
                    //Logger.getLogger(MainWindow.class.getName()).log(Level.SEVERE, null, ex);
                }
            }
          };
        cambiarDirectorioMenu.addActionListener(cambioDirEv);
        cambiarDirectorioIcono.addActionListener(cambioDirEv);
        
        /* BOTÓN CONTINUAR*/
        ActionListener botonContinuarEv = new ActionListener() { 
            @Override
            public void actionPerformed(ActionEvent evento) {
                    everyoneInvisible();
                    panelStandby.setVisible(true);
            }
        };
        botonContinuar.addActionListener(botonContinuarEv);
        
        /* SALIR */
        ActionListener disposeVentana = new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if(enJuego){cronometro.stop();}
              dispose();
            }
          };
        salirMenu.addActionListener(disposeVentana);
        salirIcono.addActionListener(disposeVentana);
        salirBoton.addActionListener(disposeVentana);
    }
    
    ActionListener gestorCrono = new ActionListener() { //Gestor de eventos del timer para la barra temporal
        @Override
        public void actionPerformed(ActionEvent evento) {
                if(barraTemporal.getValorBarraTemporal()<barraTemporal.getValorMaximo())
                { barraTemporal.setValorBarraTemporal(barraTemporal.getValorBarraTemporal()+VELOCIDAD); }
                else
                {   //FIN JUEGO
                    cronometro.stop();
                    System.out.println("fin juego");
                    enJuego = false;
                    partidaFin(false);
                }
        }
    };
    
    /* FUNCIONES QUE EJECUTAN LOS DIFERENTES BOTONES */
    private void everyoneInvisible(){ //Hace invisibles todos los componentes del panelVisualizaciones
        panelStandby.setVisible(false);
        panelPartida.setVisible(false);
        panelHistorial.setVisible(false);
        panelImagenSolucion.setVisible(false); 
    }
    
    private void histGeneralEv() throws PartidaEnJuego{ //Evento "historial general"
        if(enJuego){throw new PartidaEnJuego();}
        everyoneInvisible();
        panelHistorial.setVisible(true);
        try {
            setHistorial(false);
        } catch (JugadorInexistente ex) {
            everyoneInvisible();
            panelStandby.setVisible(true);
        }
    }
    
    private void selectDir() throws PartidaEnJuego{ //Muestra el diálogo de seleccionar directorio de imagenes y guarda el directorio elegido
        if(enJuego){throw new PartidaEnJuego();}
        JFileChooser fc = new JFileChooser();
        fc.setCurrentDirectory(new java.io.File(dirStr)); 
        fc.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);
        int returnVal = fc.showSaveDialog(this);
        if (returnVal == JFileChooser.APPROVE_OPTION) {
            File yourFolder = fc.getSelectedFile();
            dirStr = yourFolder.getAbsolutePath();
            System.out.println("Directorio seleccionado: " + dirStr);
        }
    }
    
    private void histSel() throws PartidaEnJuego{ //Funcion para mostrar un JOptionPane para la opcion 'historial selectivo'
        if(enJuego){throw new PartidaEnJuego();}
        JPanel panel = new JPanel(new GridLayout(3, 1));

        Font font = new Font("Arial", Font.BOLD, 16);
        JLabel label1 = new JLabel("HISTORIAL JUGADOR");
        label1.setFont(font);
        label1.setForeground(Color.YELLOW);
        JLabel label2 = new JLabel("INTRODUCIR NOMBRE DEL JUGADOR");
        label2.setFont(font);
        label2.setForeground(Color.YELLOW);
        JTextField textField1 = new JTextField();

        panel.add(label1);
        panel.add(label2);
        panel.add(textField1);
        panel.setBackground(Color.BLACK);
        
        UIManager.put("OptionPane.background", Color.BLACK); 
        UIManager.put("Panel.background", Color.BLACK);

        int option = JOptionPane.showConfirmDialog(this, panel, "Input", JOptionPane.OK_CANCEL_OPTION);
        if (option == JOptionPane.OK_OPTION) {
            System.out.println(textField1.getText());
            jugadorSelectivo = textField1.getText();
            try {
                setHistorial(true);
                everyoneInvisible();
                panelHistorial.setVisible(true);
            } catch (JugadorInexistente ex) {
                everyoneInvisible();
                panelStandby.setVisible(true);
            }
        }
    }
    
    private void dialogoCrearPartida() throws PartidaEnJuego { //Crear el diálogo para "Crear partida"
        if(enJuego){throw new PartidaEnJuego();}
        PartidaDialog dialogo = new PartidaDialog(this);
    }
    
    private void setHistorial(boolean selec) throws JugadorInexistente{
        FileIn filIn = new FileIn(partidasFile);
        try {
            filIn.open();
        } catch (Exception ex) {
            System.out.println("got Exception opening file");
            throw new JugadorInexistente(false);
        }
        Partida[] partidas = new Partida[0];
        if(selec){
            partidas = filIn.returnAllPartidas(jugadorSelectivo);
        }else{
            partidas = filIn.returnAllPartidas();
        }
        if(partidas.length == 0){
            throw new JugadorInexistente(selec);
        }
        DateTimeFormatter FormatoHorario = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
        areaVisualizacionResultados.setText("HISTORIAL \n");
        for(int i = partidas.length-1;i>=0;i--){ //Se supone que las ultimas partidas del array seran las mas recientes
            String fechaTexto = partidas[i].getFecha().format(FormatoHorario);
            String partidaEnTexto = "JUGADOR: "+partidas[i].getNombre()+"    - FECHA: "+fechaTexto+"  - PUNTOS: "+partidas[i].getPuntos();
            System.out.println(partidaEnTexto);
            areaVisualizacionResultados.append(partidaEnTexto+"\n");
        }
    }
    
    /* FUNCIÓN DE RETORNO DEL DIÁLOGO PartidaDialog */
    public void retornoDialogo(String[] str3) throws ForaDeRang, NoEsNumero{         //Funcion llamada por el diálogo "Crear Partida", crea la partida
        try{ //try para comprobar que hay imagenes válidas
            for(int i=0;i<str3.length;i++){
                System.out.println(str3[i]);
            }
            Integer nF;  //Num filas (diviison horizontal)
            Integer nC;  //Num columnas (division vertical)
            try{
                nF=Integer.parseInt(str3[1]);
                nC=Integer.parseInt(str3[2]);  
            }catch(NumberFormatException exc){
                throw new NoEsNumero();
            }
            if(nF>50 || nC >50 || nC<2 || nF <2){
                throw new ForaDeRang();
            }
            partidaActual = new Partida(str3[0],nF*nC);
            CambioImagenesEv cie = new CambioImagenesEv(this);
            panelSubImagenes ppart = new panelSubImagenes(panelPartida.getWidth(), panelPartida.getHeight()-55, nF, nC, dirStr,cie);
            //Ppart puede causar la excepción: NoHiHaImatges ==> En este caso el try acaba aquí y pasariamos a la gestión en el catch
            panelImagenes = ppart; //Si no, asignamos este panelSubImagenes al JPanel panelImagenes
            panelPartida.add(panelImagenes,BorderLayout.CENTER);
            panelImagenes.setVisible(true);

            //CREAMOS Y ACTIVAMOS CRONÓMETRO
            FACTOR_VELOCIDAD = FACTOR_REAL*((nF*nC)/4);
            int DIMENSION_BARRA = panelPartida.getWidth();
            VELOCIDAD=DIMENSION_BARRA/FACTOR_VELOCIDAD;
            barraTemporal=new BarraTemporal(DIMENSION_BARRA);
            barraTemporal.setValorMinimo(0);
            barraTemporal.setValorMaximo(2000);
            barraTemporal.setValorBarraTemporal(0);
            panelPartida.add(barraTemporal,BorderLayout.SOUTH);
            barraTemporal.setVisible(true);
            cronometro=new Timer(100,gestorCrono);  
            //cronometro.start();
            enJuego = true;
            
            //Cogemos la imagen fuente a través del método para ello en panelSubImagenes y la hacemos como icono de la JLabel 
            BufferedImage imagenFuente = ppart.retornarImagen();
            imagenSolucion.setIcon(new ImageIcon(imagenFuente));
            imagenSolucion.setVisible(true);
            panelImagenSolucion.revalidate();
            panelImagenSolucion.repaint();
            panelImagenSolucion.setVisible(false);

            //Ya está todo listo así que activamos el panelPartida y activamos el crono
            everyoneInvisible();
            cronometro.start();
            panelPartida.setVisible(true);
        }catch(panelSubImagenes.NoHiHaImatges ex){
            everyoneInvisible();
            partidaActual = null;
            panelStandby.setVisible(true);
        }
    }
    
    /* FUNCIÓN DE RETORNO UNA VEZ ACABA LA PARTIDA (victoriosa o no) */
    public void partidaFin(boolean victoria){
        if(!victoria){partidaActual.setPuntos(0);}
        int puntos = partidaActual.getPuntos();
        FileIn fi = new FileIn(partidasFile);
        Partida[] partidas = new Partida[1];
        try {
            fi.open();
            Partida[] partidasF = fi.returnAllPartidas(); //Partidas fichero originalmente
            partidas = new Partida[partidasF.length+1];
            for(int i=0;i<partidasF.length;i++){
                partidas[i] = partidasF[i];
                System.out.println("partida "+i);
            }
        } catch (Exception ex) {
            partidas = new Partida[1]; 
            System.out.println("partida EXCECPTION");
        }
        partidas[partidas.length-1] = partidaActual;
        System.out.println("partidaS LENGTH "+partidas.length);
        FileOut fo = new FileOut(partidasFile);
        fo.open();
        fo.writePartidas(partidas);
        fo.close();
        partidaActual = null;
        cronometro.stop();
        if(victoria){JOptionPane.showMessageDialog(this, "¡¡¡ENHORABUENA!!! LO HAS CONSEGUIDO, HAS OBTENIDO "+puntos+" PUNTOS.");}
        else{JOptionPane.showMessageDialog(this, "NO LO HAS CONSEGUIDO - EL TIEMPO HA TERMINADO");}
        enJuego = false;
        barraTemporal.setVisible(false);
        panelImagenes.setVisible(false);
        panelPartida.setVisible(false);
        panelImagenSolucion.setVisible(true);
        barraTemporal = null;
    }
    
    /* CLASES GESTIÓN ERRORES ==> Muestran diálogos Java Swing al usuario final */
    public class ForaDeRang extends Exception{
        public ForaDeRang(){
            System.out.println("ERROR: El rang ha de ser minim 2x2 y màxim 50x50");
            errorDialog();
        }
        private void errorDialog(){
            JOptionPane.showMessageDialog(null, "El puzzle ha de ser mín 2x2 i max. 50x50");
        }
    }
    
    public class NoEsNumero extends Exception{
        public NoEsNumero(){
            System.out.println("ERROR: Has d'introduir un número.");
            errorDialog();
        }
        private void errorDialog(){
            JOptionPane.showMessageDialog(null, "ERROR: Has d'introduir un nnúmero.");
        }
    }
    
    public class JugadorInexistente extends Exception{
        public JugadorInexistente(boolean selec){
            if(selec){System.out.println("ERROR: No existe un jugador con ese nombre en el historial.");}
            else{System.out.println("ERROR: No hay ningún registro en el historial.");}
            errorDialog(selec);
        }
        private void errorDialog(boolean selec){
            if(selec){JOptionPane.showMessageDialog(null, "ERROR: No existe un jugador con ese nombre en el historial.");}
            else{JOptionPane.showMessageDialog(null, "ERROR: No hay elementos en el historial.");}
        }
    }
    
    public class PartidaEnJuego extends Exception{
        public PartidaEnJuego(){
            super("ERROR: Has de acabar la partida o salr de la aplicación.");
            this.setStackTrace(new StackTraceElement[0]);
            errorDialog();
        }
        private void errorDialog(){
            JOptionPane.showMessageDialog(null, "ANTES DEBES TERMINAR LA PARTIDA EN CURSO");
        }
    }
}
