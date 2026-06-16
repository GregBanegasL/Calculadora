package calculadora;

import Evento.Evento;
import vista.JframeVista;

public class Calculadora {

    public static void main(String[] args) {
        System.out.println("Calculadora Iniciada");

        JframeVista vistaUnica = new JframeVista();
        
        new Evento(vistaUnica); 
    }
}
