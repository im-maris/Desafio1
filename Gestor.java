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
                String titulo = (String) JOptionPane.showInputDialog("Ingrese el titulo");
                String autor = (String) JOptionPane.showInputDialog("Ingrese el autor");
                String paginas = (String) JOptionPane.showInputDialog("Ingrese el numero de paginas");
                String editorial = (String) JOptionPane.showInputDialog("Ingrese el editorial");
                int isbn = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el isbn"));
                int anio = Integer.parseInt(JOptionPane.showInputDialog("Ingrese un año"));

                Libros libroExistente = null;
                for (Libros lib : libros) {
                    if (lib.getTitulo().equalsIgnoreCase(titulo) &&
                            lib.getAutor().equalsIgnoreCase(autor) &&
                            lib.getEditorial().equalsIgnoreCase(editorial) &&
                            lib.getPaginas().equals(paginas) &&
                            lib.getIsbn() == isbn &&
                            lib.getAnio() == anio) {
                        libroExistente = lib;
                        break;
                    }
                }

                if (libroExistente != null) {
                    libroExistente.setDisponibles(libroExistente.getDisponibles() + 1);
                    JOptionPane.showMessageDialog(null, "El libro ya existía, se sumó 1 a las existencias."); //No funciona como se espera, se sigue duplicando
                } else {
                    int existencias = 1;
                    String codigo = "LIB" + String.format("%05d", libros.size() + 1);
                    Libros libro = new Libros(codigo, titulo, existencias, autor, paginas, editorial, isbn, anio);

                    MaterialBD bd = new MaterialBD();
                    bd.agregarMaterial(libro);
                }
                break;

                case "Revista":
                    break;

        }

    }
    // C.LISTA
    public void listaMaterial(){

        StringBuilder infoLibros = new StringBuilder();

        for (int i = 0; i<libros.size(); i++){
            Libros libro = libros.get(i);
            infoLibros.append("\nD E S C R I P C I O N \n");
            infoLibros.append("Titulo: ").append(libro.getTitulo()).append(" | ").append(libro.getAnio()).append("\n");
            infoLibros.append("Autor: ").append(libro.getAutor()).append("\n");
            infoLibros.append("Editorial: ").append(libro.getPaginas()).append("\n");
            infoLibros.append("ISBN: ").append(libro.getIsbn()).append(" | ").append(libro.getCodigo()).append("\n");
            infoLibros.append("Disponibles: ").append(libro.getDisponibles()).append("\n");
        }

        JOptionPane.showMessageDialog(null, infoLibros.toString());

    }

    public void modificarMaterial(){
        String tipo = (String) JOptionPane.showInputDialog(null,
                "Selecciona el tipo de material:",
                "Modificar material",
                JOptionPane.QUESTION_MESSAGE,
                null,
                new String[]{"Libro", "Revista", "CD", "DVD"},
                "Libro");

        if (tipo == null) return;

        switch (tipo){

            case "Libro":

                String buscarCodigo = (String) JOptionPane.showInputDialog("Ingrese el codigo del libro");
                Libros libroEncontrado = null;
                for (Libros lib : libros) {
                    if (lib.getCodigo().equals(buscarCodigo)) {
                        libroEncontrado = lib;
                        break;
                    }
                }
                if (libroEncontrado == null){
                    JOptionPane.showMessageDialog(null, "No se encontró el libro con ese código.");
                    return;
                }

                String opcion = (String) JOptionPane.showInputDialog(null,
                        "Selecciona ue deseas modificar:",
                        "Modificar material",
                        JOptionPane.QUESTION_MESSAGE,
                        null,
                        new String[]{"Titulo", "Autor", "Numero de Paginas", "Editorial", "ISBN", "Año de publicacion"},
                        "Titulo");
                if (opcion == null) return;
                Modificacionlibro(opcion, libroEncontrado);
                break;

            case "Revista":
                break;

        }


    }

    public void Modificacionlibro (String opcion, Libros libroE){

        switch (opcion){
            case "Titulo":
                String nuevoTitulo = (String) JOptionPane.showInputDialog("Ingrese el nuevo Titulo");
                libroE.setTitulo(nuevoTitulo);
            break;
        }

    }


}
