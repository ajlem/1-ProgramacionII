package prog2_final.Swing;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class PartidaDialog extends JDialog {
    String[] str3 = new String[3];
    MainWindow mainWindow;
    
    JButton confirmButton = new JButton("Confirm");
    JDialog dialog;
    
    public PartidaDialog(MainWindow mainWindow){
        this.mainWindow = mainWindow;
        dialog = new JDialog(mainWindow, "INTRODUCCIÓN DATOS", true);
        initComponentes();
    }

    private void initComponentes(){
        dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);  
        dialog.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosed(WindowEvent e) {
                //mainWindow.retornoDialogo(false,str3);
            }
        });
        
        dialog.setSize(400, 300);
        dialog.getContentPane().setBackground(Color.BLACK);
        dialog.setLayout(new BorderLayout());

        JPanel panel = new JPanel(new GridLayout(3, 2));
        panel.setBackground(Color.BLACK);

        Font font = new Font("Arial", Font.BOLD, 17);
        JLabel label1 = new JLabel("NOMBRE JUGADOR");
        label1.setForeground(Color.WHITE);
        label1.setFont(font);
        JTextField textField1 = new JTextField();
        JLabel label2 = new JLabel("NÚMERO DE SUBDIVISIONES HORIZONTAL");
        label2.setForeground(Color.WHITE);
        label2.setFont(font);
        JTextField textField2 = new JTextField();
        JLabel label3 = new JLabel("NÚMERO DE SUBDIVISIONES VERTICAL");
        label3.setForeground(Color.WHITE);
        label3.setFont(font);
        JTextField textField3 = new JTextField();

        panel.add(label1);
        panel.add(textField1);
        panel.add(label2);
        panel.add(textField2);
        panel.add(label3);
        panel.add(textField3);

        JPanel buttonPanel = new JPanel();
        buttonPanel.setBackground(Color.BLACK);

        confirmButton.setPreferredSize(new Dimension(720, 30/*confirmButton.getPreferredSize().height*/));
        confirmButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                str3[0] = textField1.getText();
                str3[1] = textField2.getText();
                str3[2] = textField3.getText();
                try {
                    mainWindow.retornoDialogo(str3);
                } catch (MainWindow.ForaDeRang ex) {
                    //Logger.getLogger(PartidaDialog.class.getName()).log(Level.SEVERE, null, ex);
                } catch (MainWindow.NoEsNumero ex) {
                    //Logger.getLogger(PartidaDialog.class.getName()).log(Level.SEVERE, null, ex);
                }
                dialog.dispose();
            }
        });
        buttonPanel.add(confirmButton);

        dialog.add(panel, BorderLayout.CENTER);
        dialog.add(buttonPanel, BorderLayout.SOUTH);
        dialog.setLocationRelativeTo(this);
        dialog.pack();
        dialog.setMinimumSize(dialog.getSize());
        dialog.setVisible(true);
    }
}
