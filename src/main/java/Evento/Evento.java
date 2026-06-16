package Evento;

import vista.JframeVista;

/**
 *
 * @author Gregory
 */
public class Evento {
    
    JframeVista vista; 
    int numeroNuevo;
    
    public Evento(JframeVista vistaCompartida) {
        this.vista = vistaCompartida;
        this.vista.setVisible(true);
        this.vista.setLocationRelativeTo(null);
        

        inicializarCamposValores();

        this.vista.getBtnAplicar().addActionListener(e -> setLabels());
    }
    

    private void inicializarCamposValores() {
        vista.getTxtV1().setText("1");
        vista.getTxtV2().setText("2");
        vista.getTxtV3().setText("3");
        vista.getTxtV4().setText("4");
        vista.getTxtV5().setText("5");
        vista.getTxtV6().setText("6");
        vista.getTxtV7().setText("7");
        vista.getTxtV8().setText("8");
        vista.getTxtV9().setText("9");
        vista.getTxtV10().setText("10");
        vista.getTxtV11().setText("11");
        vista.getTxtV12().setText("12");
    }
    
    public void setLabels(){
        try {

            numeroNuevo = Integer.parseInt(vista.getTxtNumeroNuevo().getText().trim());
            
            // 4. Actualiza las etiquetas multiplicadoras (n1 a n12)
            vista.getN1().setText(String.valueOf(numeroNuevo));
            vista.getN2().setText(String.valueOf(numeroNuevo));
            vista.getN3().setText(String.valueOf(numeroNuevo));
            vista.getN4().setText(String.valueOf(numeroNuevo));
            vista.getN5().setText(String.valueOf(numeroNuevo));
            vista.getN6().setText(String.valueOf(numeroNuevo));
            vista.getN7().setText(String.valueOf(numeroNuevo));
            vista.getN8().setText(String.valueOf(numeroNuevo));
            vista.getN9().setText(String.valueOf(numeroNuevo));
            vista.getN10().setText(String.valueOf(numeroNuevo));
            vista.getN11().setText(String.valueOf(numeroNuevo));
            vista.getN12().setText(String.valueOf(numeroNuevo));


            vista.getTxtr1().setText(String.valueOf(numeroNuevo * 1));
            vista.getTxtr2().setText(String.valueOf(numeroNuevo * 2));
            vista.getTxtr3().setText(String.valueOf(numeroNuevo * 3));
            vista.getTxtr4().setText(String.valueOf(numeroNuevo * 4));
            vista.getTxtr5().setText(String.valueOf(numeroNuevo * 5));
            vista.getTxtr6().setText(String.valueOf(numeroNuevo * 6));
            vista.getTxtr7().setText(String.valueOf(numeroNuevo * 7));
            vista.getTxtr8().setText(String.valueOf(numeroNuevo * 8));
            vista.getTxtr9().setText(String.valueOf(numeroNuevo * 9));
            vista.getTxtr10().setText(String.valueOf(numeroNuevo * 10));
            vista.getTxtr11().setText(String.valueOf(numeroNuevo * 11));
            vista.getTxtr12().setText(String.valueOf(numeroNuevo * 12));

        } catch (NumberFormatException e) {
            javax.swing.JOptionPane.showMessageDialog(vista, "Por favor, ingresa un número entero válido.");
        }
    }
}
