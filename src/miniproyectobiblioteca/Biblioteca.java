package miniproyectobiblioteca;

public class Biblioteca {

    private String nombre;
    private String direc;
    private int capa;
    private Libro[] libros;
    private String horarioAten;
    private String telefono;
    private int cantLibros;

    public Biblioteca(String nombre, String direc, int capa, String horarioAten, String telefono) {
        this.nombre = nombre;
        this.direc = direc;
        this.capa = capa;
        this.horarioAten = horarioAten;
        this.telefono = telefono;
        this.libros = new Libro[capa];
        this.cantLibros = 0;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDireccion() {
        return direc;
    }

    public void setDireccion(String direc) {
        this.direc = direc;
    }

    public int getCapacidad() {
        return capa;
    }

    public void setCapacidad(int capa) {
        this.capa = capa;
        Libro[] nuevosLibros = new Libro[capa];
        for (int i = 0; i < Math.min(this.cantLibros, capa); i++) {
            nuevosLibros[i] = this.libros[i];
        }
        this.libros = nuevosLibros;
        if (this.cantLibros > capa) {
            this.cantLibros = capa;
        }
    }

    public Libro[] getLibros() {
        return libros;
    }

    public void setLibros(Libro[] libros) {
        this.libros = libros;
        this.cantLibros = 0;
        for (Libro libro : libros) {
            if (libro != null) {
                this.cantLibros++;
            }
        }
    }

    public String getHorarioAtencion() {
        return horarioAten;
    }

    public void setHorarioAtencion(String horarioAtencion) {
        this.horarioAten = horarioAtencion;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public int getCantidadLibros() {
        return cantLibros;
    }

    @Override
    public String toString() {
        return "Biblioteca{"
                + "nombre='" + nombre + '\''
                + ", direccion='" + direc + '\''
                + ", capacidad=" + capa
                + ", cantidadLibros=" + cantLibros
                + ", horarioAtencion='" + horarioAten + '\''
                + ", telefono='" + telefono + '\''
                + '}';
    }
    public void agregarLibro(Libro libro){
        if (cantLibros < capa) {
            libros[cantLibros] = libro;
            cantLibros++;
            System.out.println("Libro '" + libro.getTitulo() + "' agragando a la biblioteca.");
        } else {
            System.out.println("No hay capacidad para mas libros en la biblioteca.");
        }
    }
    
    public Libro buscarLibroXTitulo(String titulo) {
        for (int i = 0; i < cantLibros; i++) {
            if (libros[i].getTitulo().equalsIgnoreCase(titulo)) {
                return libros[i];
            }
        }
        return null;
    }
}
