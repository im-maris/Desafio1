

public class Libros extends Materiales{
    private String autor;
    private String paginas;
    private String editorial;
    private int isbn;
    private int anio;

    public Libros(String codigo, String titulo, int disponibles, String autor, String paginas, String editorial, int isbn, int anio) {
        super(codigo, titulo, disponibles);
        this.autor = autor;
        this.paginas = paginas;
        this.editorial = editorial;
        this.isbn = isbn;
        this.anio = anio;
    }

    @Override
    public String mostrarInfo(){
        return codigo + " " + titulo + " " +  disponibles + " " + autor + " " + paginas + " " + editorial + " " + isbn + " " + anio;
    }

    //Getters

    public String getAutor() {
        return autor;
    }
    public String getPaginas() {return paginas;}
    public String getEditorial() {return editorial;}
    public int getIsbn() {return isbn;}
    public int getAnio() {return anio;}

    //Setters
    public void setPaginas(String Paginas) {}
    public void setAutor(String Autor) {}
    public void setEditorial(String Editorial) {}




}
