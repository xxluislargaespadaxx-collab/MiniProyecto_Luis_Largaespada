package miniproyectobiblioteca;

public class MiniProyectoBiblioteca {

    public static void main(String[] args) {
        Libro libro1 = new Libro("Cien anos de Soledad", "Gabriel Garcia Marquez", "Sudamericana", 496, "Realismo magico", 25.99);
        Libro libro2 = new Libro("1984", "George Orwell", "Debolsillo", 398, "Ciencia Ficcion", 18.50);
        Libro libro3 = new Libro("Don Quijote de la Mancha", "Miguel de Servantes", "Editorial Castalia", 863, "Novela", 30.75);
        Libro libro4 = new Libro("El Principito", "Antonie de Saint-Exupery", "Salamandra", 96, "Fabula", 15.99);
        Libro libro5 = new Libro("Rayuela", "Julio Cortázar", "Alfaguara", 736, "Novela experimental", 28.40);

        Biblioteca biblioteca = new Biblioteca("Biblioteca Central", "Calle Principal 123", 3, "9:00-18:00", "3325-1417");

        biblioteca.agregarLibro(libro1);
        biblioteca.agregarLibro(libro2);
        biblioteca.agregarLibro(libro3);
        biblioteca.agregarLibro(libro4);
        biblioteca.agregarLibro(libro5);

        System.out.println("------Informacion de la Biblioteca------");
        System.out.println(biblioteca.toString());

        System.out.println("------Busqueda de Libros------");
        Libro libroEncon = biblioteca.buscarLibroXTitulo("1984");
        if (libroEncon != null) {
            System.out.println("Libro encontrado: " + libroEncon.getTitulo() + " por " + libroEncon.getAutor());
        } else {
            System.out.println("No se encontro el libro en la biblioteca.....");
        }

        Libro libroNoEncon = biblioteca.buscarLibroXTitulo("Harry Potter");
        if (libroNoEncon != null) {
            System.out.println("El libro 'Harry Potter' no esta Disponible en la Biblioteca.");
        }

        System.out.println("------Gestion de Inventario------");
        System.out.println("------Aplicando promociones especiales------");
        for (int i = 0; i < biblioteca.getCantidadLibros(); i++) {
            Libro libro = biblioteca.getLibros()[i];
            if (libro.getEditorial().equals("Debolsillo")) {
                System.out.println("Aplicando descuento a libro Debolsillo: " + libro.getTitulo());

                libro.apliDescuento(15);
            }
        }

        System.out.println("------Categorizacion de libros por Tamanos------");
        int librosVoluminosos = 0;
        for (int i = 0; i < biblioteca.getCantidadLibros(); i++) {
            Libro libro = biblioteca.getLibros()[i];
            if (libro.esVoluminoso()) {
                librosVoluminosos++;
                System.out.println("Libro voluminosos: '" + libro.getTitulo() + "' (" + libro.getnumPag() + " paginas )");
            }
        }
        System.out.println("Total de libros voluminosos en la biblioteca: " + librosVoluminosos);

        System.out.println("------Analisis de la Coleccion-----");
        System.out.println("---Libros agrupados por editorial---");
        for (int i = 0; i < biblioteca.getCantidadLibros(); i++) {
            Libro libro = biblioteca.getLibros()[i];
            System.out.println(". " + libro.getTitulo() + " -Editorial: " + libro.getEditorial());
        }

        System.out.println("=====CATALOGO COMPLETO DE LA BIBLIOTECA=====");
        for (int i = 0; i < biblioteca.getCantidadLibros(); i++) {
            System.out.println((i + 1) + ". " + biblioteca.getLibros()[i].toString());
        }

        System.out.println("=====INFORME FINAL=====");
        System.out.println("La biblioteca '" + biblioteca.getNombre() + "' cuenta con " + biblioteca.getCantidadLibros() + "libros de un total de " + biblioteca.getCapacidad() + " Disponibles.");
        System.out.println("Puede visitarnos en: " + biblioteca.getDireccion());
        System.out.println("Horario de Atencion: " + biblioteca.getHorarioAtencion());
        System.out.println("Telefono: " + biblioteca.getTelefono());
    }

}
