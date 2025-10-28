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
                                    "codigo INT PRIMARY KEY IDENTITY(1,1), " +   // autoincremental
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

    public void recorrerTabla(Materiales m) {
        Connection conn = ConexionSQL.conectar();
        if (conn != null) {
            if (m instanceof Libros) {
                Libros libro = (Libros) m;
                String codigo = libro.getCodigo();
                String titulo = libro.getTitulo();
                String autor = libro.getAutor();
                int paginas = libro.getPaginas();
                String editorial = libro.getEditorial();
                int isbn  = libro.getIsbn();
                int anio = libro.getAnio();
                int disponibles = libro.getDisponibles(); // valor inicial

                String sqlSelect = "SELECT * FROM LIBROS WHERE titulo = ? AND autor = ? AND editorial = ? AND paginas = ? AND isbn = ? AND anio = ?";
                PreparedStatement psSelect = conn.prepareStatement(sqlSelect);
                psSelect.setString(1, titulo);
                psSelect.setString(2, autor);
                psSelect.setString(3, editorial);
                psSelect.setInt(4, paginas);
                psSelect.setInt(5, isbn);
                psSelect.setInt(6, anio);

                ResultSet rs = psSelect.executeQuery();

                if (rs.next()) {
                    // Si existe, actualizar disponibles
                    int disponiblesBD = rs.getInt("disponibles"); // **nuevo nombre**
                    String updateSql = "UPDATE LIBROS SET disponibles = ? WHERE isbn = ?";
                    PreparedStatement psUpdate = conn.prepareStatement(updateSql);
                    psUpdate.setInt(1, disponiblesBD + 1);
                    psUpdate.setInt(2, isbn);
                    psUpdate.executeUpdate();
                    psUpdate.close();

                    System.out.println("El libro ya existía, se sumó 1 a las existencias.");
                } else {
                    // Aquí va la lógica para insertar nuevo libro si no existe
                }

                rs.close();
                psSelect.close();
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
                System.out.println("Libro insertado");
                conn.close();

            }catch(Exception e){
                System.out.println("Error al insertar: " + e.getMessage());

            }

        }

    }
}