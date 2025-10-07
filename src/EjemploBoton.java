import javax.swing.*;
import java.awt.event.*;

public class EjemploBoton extends JFrame {
    private JButton boton;

    public EjemploBoton() {
        setTitle("Nalguear a Gaybriel");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(300, 200);

        boton = new JButton("Nalgear a Gaybriel");

        boton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JOptionPane.showMessageDialog(null, "¡A Gaybriel le gusto!");
            }
        });

        add(boton);
        setVisible(true);
    }
}
