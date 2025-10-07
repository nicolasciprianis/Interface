import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;


public class Main {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Velvet Room");
        frame.setSize(500 , 300);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JButton boton = new JButton("PERSONA");
        JLabel etiqueta = new JLabel("Welcome to the Velvet Room!");
        JTextField texto = new JTextField(20);

        Container container = new Container();

        frame.add(boton);
        frame.add(etiqueta);
        frame.add(texto);
        frame.setLayout(new java.awt.GridBagLayout());


        frame.setVisible(true);


    }

    public void contadorClick(){
        int clicks = 0;
        System.out.println(clicks);
        clicks++;
    }
}
