package PaqGC05;

import PaqGC05.mediBot.MediBot;
import PaqGC05.mediBot.Medicamento;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Main extends JFrame {

    public static void main(String[] args) {

        Main myFrame = new Main();


        System.out.println("Bienvenido a la farmacia");

    }
    private JTextField nomMedicamento;
    private JTextField uds;
    private JButton btnDispensar;
    private JButton btnVerMedsDis;
    private JButton btnReponerStock;
    private JButton btnVerDispensadores;
    private JRadioButton verDispensador1RadioButton;
    private JRadioButton verDispensador2RadioButton;
    private JRadioButton verDispensador3RadioButton;
    private JRadioButton verDispensador4RadioButton;
    private JPanel mainPanel;
    private JTextArea pantalla;
    private JLabel icono;


    public Main(){
        MediBot asistente = new MediBot(4);
        setContentPane(mainPanel);
        setTitle("Farmacia G05");
        setSize(1000, 630);
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        setVisible(true);


        btnDispensar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                asistente.resetSacados();

                String nombre = nomMedicamento.getText();

                String unidadesText = uds.getText();
                int unidadesNum = 0; //unidades pasadas a entero.



                try{
                    unidadesNum = Integer.parseInt(unidadesText);
                }
                catch (NumberFormatException a){
                        unidadesNum=1;
                }

                finally{
                    if (unidadesNum>0){
                        asistente.dameMedicamento(nombre, unidadesNum);
                            //Muestro los medicamentos dispensados por el cliente

                        pantalla.setText("");

                        pantalla.append("Medicamentos dispensados:\n");

                            pantalla.append(asistente.muestraSacados() + "\n"); // Agregar el medicamento y un salto de línea

                    }

                    nomMedicamento.setText("");
                    uds.setText("");

                }



            }
        });


        btnVerMedsDis.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Limpiar el TextArea antes de mostrar los medicamentos
                pantalla.setText("");
                pantalla.append("Medicamentos totales dispensados:\n");

                // Recorrer la lista de medicamentos sacados y agregar cada uno al TextArea
                pantalla.append(asistente.muestraAcumulados() + "\n");
            }
        });



        btnReponerStock.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                asistente.reponer();

                pantalla.setText("");
                pantalla.append("Stock repuesto\n");
            }

        });
        

        btnVerDispensadores.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String todos = asistente.muestraDispensadores().toString();

                pantalla.setText("");

                // Recorrer la lista de medicamentos sacados y agregar cada uno al TextArea
                pantalla.append(todos);
            }
        });

        ButtonGroup buttonGroup = new ButtonGroup();
        buttonGroup.add(verDispensador1RadioButton);
        buttonGroup.add(verDispensador2RadioButton);
        buttonGroup.add(verDispensador3RadioButton);
        buttonGroup.add(verDispensador4RadioButton);


        verDispensador1RadioButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String dispensador1 = asistente.muestraDispensador(0).toString();
                pantalla.setText(dispensador1);
            }
        });

        verDispensador2RadioButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String dispensador2 = asistente.muestraDispensador(1).toString();
                pantalla.setText(dispensador2);
            }
        });

        verDispensador3RadioButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String dispensador3 = asistente.muestraDispensador(2).toString();;
                pantalla.setText(dispensador3);
            }
        });

        verDispensador4RadioButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String dispensador4 = asistente.muestraDispensador(3).toString();
                pantalla.setText(dispensador4);
            }
        });


    }


    private void createUIComponents() {
        // TODO: place custom component creation code here
    }
}
