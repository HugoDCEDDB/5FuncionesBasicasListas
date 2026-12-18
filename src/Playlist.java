import java.util.ArrayList;

/**
 * Lista de reproducción con un nombre y un conjunto de canciones.
 * Permite añadir canciones, buscarlas y calcular su duración.
 */
public class Playlist {
    private String nombre;
    private ArrayList<Cancion> canciones;

    /**
     * Crea una playlist vacía con el nombre indicado.
     *
     * @param nombre nombre de la playlist
     */
    public Playlist(String nombre) {
        this.nombre = nombre;
        this.canciones = new ArrayList<Cancion>();
    }

    /**
     * Añade una canción al final de la playlist.
     *
     * @param c canción que se va a añadir
     */
    public void agregarCancion(Cancion c) {
        canciones.add(c);
    }

    /**
     * Escribe por pantalla el nombre de la playlist y una línea por canción.
     */
    public void mostrarPlaylist() {
        System.out.println("Playlist: " + nombre);
        for (int i = 0; i < canciones.size(); i++) {
            Cancion c = canciones.get(i);
            System.out.println("- " + c.getTitulo() + " (" + c.getArtista() + ") - " + c.getDuracion() + " s");
        }
    }

    /**
     * Cuenta las canciones que hay en la playlist.
     *
     * @return el número de canciones
     */
    public int getNumeroCanciones() {
        return canciones.size();
    }

    /**
     * Suma la duración de todas las canciones.
     *
     * @return la duración total en segundos
     */
    public int calcularDuracionTotal() {
        int total = 0;
        for (int i = 0; i < canciones.size(); i++) {
            Cancion c = canciones.get(i);
            total = total + c.getDuracion();
        }
        return total;
    }

    /**
     * Cuenta las canciones de un artista.
     *
     * @param artista nombre del artista a buscar
     * @return el número de canciones de ese artista
     */
    public int contarCancionesDeArtista(String artista) {
        int contador = 0;
        for (Cancion c : canciones) {
            if (c.getArtista().equals(artista)) {
                contador = contador + 1;
            }
        }
        return contador;
    }

    /**
     * Busca una canción por su título.
     *
     * @param titulo título de la canción a buscar
     * @return la canción o null si no existe
     */
    public Cancion buscarPorTitulo(String titulo) {
        for (Cancion c : canciones) {
            if (c.getTitulo().equals(titulo)) {
                return c;
            }
        }
        return null;
    }

    /**
     * Busca la canción que más dura.
     *
     * @return la canción o null si no hay ninguna
     */
    public Cancion cancionMasLarga() {
        Cancion masLarga = null;
        for (Cancion c : canciones) {
            if (masLarga == null || c.getDuracion() > masLarga.getDuracion()) {
                masLarga = c;
            }
        }
        return masLarga;
    }

    /**
     * Elimina la canción con ese título.
     *
     * @param titulo título de la canción a eliminar
     * @return true si se eliminó
     */
    public boolean eliminarCancion(String titulo) {
        Cancion c = buscarPorTitulo(titulo);
        if (c != null) {
            canciones.remove(c);
            return true;
        }
        return false;
    }

    /**
     * Muestra por pantalla los títulos de las canciones de un artista concreto.
     *
     * @param artista nombre del artista
     */
    public void mostrarCancionesDeArtista(String artista) {
        for (Cancion c : canciones) {
            if (c.getArtista().equals(artista)) {
                System.out.println("- " + c.getTitulo());
            }
        }
    }

    /**
     * Calcula la duración media de las canciones.
     *
     * @return la duración media en segundos, o 0 si la playlist está vacía
     */
    public double calcularDuracionMedia() {
        if (canciones.isEmpty()) {
            return 0;
        }
        double total = calcularDuracionTotal();
        return total / canciones.size();
    }
}


