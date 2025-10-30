import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.Statement;
import java.util.List;
import java.util.ArrayList;

public class MaterialBD {

    public void crearTabla(Materiales m) {
        Connection conn = ConexionSQL.conectar();
        if (conn != null) {

            if (m instanceof Libros) {

                try {
                    String sql =
                            "IF NOT EXISTS (SELECT * FROM sysobjects WHERE name='LIBROS' AND xtype='U') " +
                                    "BEGIN " +
                                    "CREATE TABLE LIBROS (" +
                                    "codigo INT PRIMARY KEY IDENTITY(1,1), " +   //
                                    "autor VARCHAR(50), " +
                                    "paginas INT, " +
                                    "editorial VARCHAR(50), " +
                                    "isbn INT, " +
                                    "anio INT" +
                                    ")" +
                                    "END";

                    Statement stmt = conn.createStatement();
                    stmt.executeUpdate(sql);
                    System.out.println("Tabla LIBROS creada ");
                    conn.close();

                } catch (Exception e) {
                    System.out.println("Error al crear la tabla - " + e.getMessage());
                }
            } else {
                System.out.println("No hay conexión con la base de datos.");
            }

        }
    }


    public void agregarMaterial(Materiales m){
        Connection conn = ConexionSQL.conectar();
        if (m instanceof Libros){
            crearTabla(m);
            Libros libro = (Libros) m;
            String codigo= libro.getCodigo();
            String titulo = libro.getTitulo();
            String autor = libro.getAutor();
            String paginas = libro.getPaginas();
            String editorial = libro.getEditorial();
            int isbn  = libro.getIsbn();
            int anio = libro.getAnio();
            int disponibles = m.getDisponibles();

            try{

                String sql =
                        "INSERT INTO LIBROS (codigo, titulo, autor, paginas, editorial, isbn, anio) VALUES (?, ?, ?, ?, ?, ?, ?)";

                PreparedStatement ps = conn.prepareStatement(sql);

                ps.setString(1, codigo);
                ps.setString(2, titulo);
                ps.setString(3, autor);
                ps.setString(4, paginas);
                ps.setString(5, editorial);
                ps.setInt(6, isbn);
                ps.setInt(7, anio);
                ps.executeUpdate();
                System.out.println("Libro insertado ");
                conn.close();

            }catch(Exception e){
                System.out.println("Error al insertar: " + e.getMessage());

            }

        }

    }

    public void modificarMaterial(Materiales m, String atributo, String valor){
        Connection conn = ConexionSQL.conectar();
        if (m instanceof Libros){
            Libros libro = (Libros) m;
            String codigo = libro.getCodigo();
            String sql = "";

            try {
                switch (atributo.toLowerCase()){
                    case "codigo":
                        sql = "UPDATE LIBROS SET codigo = ? WHERE codigo = ?";
                        break;
                    case "titulo":
                        sql = "UPDATE LIBROS SET titulo = ? WHERE codigo = ?";
                        break;
                    case "autor":
                        sql = "UPDATE LIBROS SET autor = ? WHERE codigo = ?";
                        break;
                    case "paginas":
                        sql = "UPDATE LIBROS SET paginas = ? WHERE codigo = ?";
                        break;
                    case "editorial":
                        sql = "UPDATE LIBROS SET editorial = ? WHERE codigo = ?";
                        break;
                    case "isbn":
                        sql = "UPDATE LIBROS SET isbn = ? WHERE codigo = ?";
                        break;
                    case "anio":
                        sql = "UPDATE LIBROS SET anio = ? WHERE codigo = ?";
                        break;
                    default:
                        System.out.println("Atributo no válido");
                        return;
                }

                PreparedStatement ps = conn.prepareStatement(sql);

                // Si el atributo es numérico
                if (atributo.equalsIgnoreCase("isbn") || atributo.equalsIgnoreCase("anio")){
                    ps.setInt(1, Integer.parseInt(valor));
                } else {
                    ps.setString(1, valor);
                }
                ps.setString(2, codigo); // condición WHERE
                int filas = ps.executeUpdate();

                if(filas > 0){
                    System.out.println("Libro actualizado ");
                } else {
                    System.out.println("No se encontró el libro con código - " + codigo);
                }

                conn.close();

            } catch(Exception e){
                System.out.println("Error al actualizar - " + e.getMessage());
            }
        }
    }

    public void eliminarMaterial(Materiales m){
        Connection conn = ConexionSQL.conectar();
        if (m instanceof Libros){
            Libros libro = (Libros) m;
            String codigo = libro.getCodigo();

            try {
                String sql = "DELETE FROM LIBROS WHERE codigo = ?";
                PreparedStatement ps = conn.prepareStatement(sql);
                ps.setString(1, codigo);

                int filas = ps.executeUpdate(); // devuelve cuántas filas se eliminaron

                if(filas > 0){
                    System.out.println("Libro eliminad");
                } else {
                    System.out.println("No se encontró un libro con código - " + codigo);
                }

                conn.close();

            } catch(Exception e){
                System.out.println("Error al eliminar - " + e.getMessage());
            }

        }

        
    }
}
