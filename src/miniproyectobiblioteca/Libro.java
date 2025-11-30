package miniproyectobiblioteca;


public class Libro {
    private String titulo;
    private String autor;
    private String editorial;
    private int numPag;
    private String genero;
    private double precio;
    private boolean dispo;
    
    public Libro(String titulo, String autor, String editorial, int numeroPaginas, String genero, double precio) {
        this.titulo = titulo;
        this.autor = autor;
        this.editorial = editorial;
        this.numPag = numeroPaginas;
        this.genero = genero;
        this.precio = precio;
        this.dispo = true;
    }
    
    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }

    public String getAutor() { return autor; }
    public void setAutor(String autor) { this.autor = autor; }

    public String getEditorial() { return editorial; }
    public void setEditorial(String editorial) { this.editorial = editorial; }

    public int getNumeroPaginas() { return numPag; }
    public void setNumeroPaginas(int numeroPaginas) { this.numPag = numeroPaginas; }

    public String getGenero() { return genero; }
    public void setGenero(String genero) { this.genero = genero; }

    public double getPrecio() { return precio; }
    public void setPrecio(double precio) { this.precio = precio; }

    public boolean isDisponible() { return dispo; }
    public void setDisponible(boolean disponible) { this.dispo = disponible; }
}
