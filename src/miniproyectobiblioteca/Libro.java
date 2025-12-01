package miniproyectobiblioteca;

public class Libro {

    private String titulo;
    private String autor;
    private String editorial;
    private int numPag;
    private String genero;
    private double precio;
    private boolean dispo;

    public Libro(String titulo, String autor, String editorial, int numPag, String genero, double precio) {
        this.titulo = titulo;
        this.autor = autor;
        this.editorial = editorial;
        this.numPag = numPag;
        this.genero = genero;
        this.precio = precio;
        this.dispo = true;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public String getEditorial() {
        return editorial;
    }

    public void setEditorial(String editorial) {
        this.editorial = editorial;
    }

    public int getnumPag() {
        return numPag;
    }

    public void setnumPag(int numPag) {
        this.numPag = numPag;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public boolean isdispo() {
        return dispo;
    }

    public void setdispo(boolean dispo) {
        this.dispo = dispo;
    }

    @Override
    public String toString() {
        return "Libro{"
                + "Titulo='" + titulo + '\''
                + ", Autor='" + editorial + '\''
                + ", Numero de Paginas=" + numPag
                + ", Genero='" + genero + '\''
                + ", Precio=" + precio
                + ", Disponible=" + dispo
                + '}';
    }

    public void apliDescuento(double porcen) {
        this.precio = this.precio * (1 - porcen/100);
        System.out.println("Se aplico " + porcen + "% de descuento. Nuevo precio: $" + this.precio);
    }

    public boolean esVoluminoso() {
        return this.numPag > 500;
    }
}
