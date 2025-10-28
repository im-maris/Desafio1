public abstract class Materiales {
    protected String codigo;
    protected String titulo;
    protected int disponibles;

    public Materiales (String codigo, String titulo, int disponibles){
        this.codigo = codigo;
        this.titulo = titulo;
        this.disponibles = disponibles;

    }

    public abstract String mostrarInfo();

    //Getters
    public String getCodigo() {
        return codigo;
    }
    public String getTitulo() {
        return titulo;
    }
    public int getDisponibles() {
        return disponibles;
    }

    //Setters
    public void setTitulo(String titulo) {
        if(titulo != null && !titulo.isEmpty() ){
            this.titulo = titulo;
        }
    }

    public void setDisponibles(int u) {}

    public void setCodigo(String codigo) {}
}
