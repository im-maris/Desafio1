import javax.swing.*;
import java.util.ArrayList;
import java.util.List;

public class Gestor {
    private List<Libros> libros;
    private List<Materiales> materias;

    public Gestor (){
        libros = new ArrayList<>();
    }

    public void agregarMaterial(){
        String tipo = (String) JOptionPane.showInputDialog(null,
                "Selecciona el tipo de material:",
                "Agregar material",
                JOptionPane.QUESTION_MESSAGE,
                null,
                new String[]{"Libro", "Revista", "CD", "DVD"},
                "Libro");

        if (tipo == null) return;

        switch (tipo){

            case "Libro":
                String titulo = JOptionPane.showInputDialog("Ingrese el título");
                String autor = JOptionPane.showInputDialog("Ingrese el autor");
                String paginas = JOptionPane.showInputDialog("Ingrese el número de páginas");
                String editorial = JOptionPane.showInputDialog("Ingrese el editorial");
                int isbn = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el ISBN"));
                int anio = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el año"));
                MaterialBD bd = new MaterialBD();
                String codigo = bd.generarCodigo("LIBROS", "LIB");
                Libros libro = new Libros(codigo, titulo, 1, autor, paginas, editorial, isbn, anio);
                bd.agregarMaterial(libro);

                JOptionPane.showMessageDialog(null, "El libro fue agregado correctamente (o se sumó 1 a las existencias si ya existía).");
                break;
                
                case "Revista":
                    break;

        }
    }
    // C.LISTA
    public void listaMaterial(){
        
    }

    public void modificarMaterial(){
        
    }

    public void Modificacionlibro (String opcion, Libros libroE){
        
    }


}


}

