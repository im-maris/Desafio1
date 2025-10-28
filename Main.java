import javax.swing.*;
import java.awt.*; //fuente


public class Main {
    public static void main(String[] args) {
        Font fuente = new Font("Arial", Font.BOLD, 22);
        String[] opciones = {"Agregar material", "Modificar material", "Materiales disponibles", "Borrar materiales", "Buscar material", "Salir"};

        Gestor gestor = new Gestor();
        boolean continuar = true;

        while (continuar) {
            String seleccion = (String) JOptionPane.showInputDialog(
                    null,
                    "Selecciona una opción:",
                    "Mediateca",
                    JOptionPane.QUESTION_MESSAGE,
                    null,
                    opciones,
                    opciones[0]
            );

            if (seleccion == null || seleccion.equals("Salir")) {
                continuar = false; // cierra el programa
                JOptionPane.showMessageDialog(null, "¡Adiós!");
                break;
            }

            switch (seleccion) {
                case "Agregar material":
                    gestor.agregarMaterial();
                    break;
                case "Modificar material":

                    gestor.modificarMaterial();
                    break;
                case "Materiales disponibles":
                    gestor.listaMaterial();
                    break;
                case "Borrar materiales":
                    JOptionPane.showMessageDialog(null, "Borrar materiales");
                    break;
                case "Buscar material":
                    JOptionPane.showMessageDialog(null, "Buscar material");
                    break;
            }
        }
    }


}