package com.example;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class FrontendNotas extends JFrame {

    private JTextField nota1, nota2, nota3;
    private JTextArea resultado;

    public FrontendNotas() {

        setTitle("Calculadora de Notas");
        setSize(400, 350);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        setLayout(new GridLayout(6,2,5,5));

        add(new JLabel("Nota 1:"));
        nota1 = new JTextField();
        add(nota1);

        add(new JLabel("Nota 2:"));
        nota2 = new JTextField();
        add(nota2);

        add(new JLabel("Nota 3:"));
        nota3 = new JTextField();
        add(nota3);

        JButton calcular = new JButton("Calcular");
        add(calcular);

        resultado = new JTextArea();
        resultado.setEditable(false);
        add(resultado);

        calcular.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                calcularNotas();
            }
        });
    }

    private void calcularNotas() {
        try {

            Double n1 = Double.parseDouble(nota1.getText());
            Double n2 = Double.parseDouble(nota2.getText());
            Double n3 = Double.parseDouble(nota3.getText());

            if(n1<0||n1>5||n2<0||n2>5||n3<0||n3>5){
                JOptionPane.showMessageDialog(this,"Notas deben estar entre 0 y 5");
                return;
            }

            Double[] notas = {n1,n2,n3};

            Double total = n1+n2+n3;
            Double promedio = total/3;

            String nivel;
            if (promedio>=4.5) nivel="Sobresaliente";
            else if(promedio>=3.5) nivel="Bueno";
            else if(promedio>=3) nivel="Regular";
            else nivel="Deficiente";

            Adicional adicional = new Adicional();
            Double alta = adicional.notamasalta(notas);
            Double baja = adicional.notamenor(notas);
            String tendencia = adicional.tendencia(notas);

            resultado.setText(
                    "Promedio: "+promedio+
                    "\nCategoría: "+nivel+
                    "\nNota más alta: "+alta+
                    "\nNota más baja: "+baja+
                    "\n"+tendencia
            );

        } catch (NumberFormatException ex){
            JOptionPane.showMessageDialog(this,"Ingrese solo números");
        }
    }

    public static void main(String[] args) {
        new FrontendNotas().setVisible(true);
    }
}