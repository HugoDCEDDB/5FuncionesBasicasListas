/**
 * Representa una canción de una lista de reproducción
 * Guarda su título, su artista y su duración en segundos
 */
public class Cancion {
    private String titulo;
    private String artista;
    private int duracion;

    /**
     * Asigna los valores correspondientes a cancion
     * @param titulo titulo cancion
     * @param artista artista cancion
     * @param duracion duracion cancion
     */
    public Cancion(String titulo, String artista, int duracion) {
        this.titulo = titulo;
        this.artista = artista;
        this.duracion = duracion;
    }


    /**
     * Devuelve el título de la canción
     * @return el título
     */
    public String getTitulo() {
        return titulo;
    }

    /**
     * Devuelve el nombre del artista
     * @return el artista
     */
    public String getArtista() {
        return artista;
    }

    /**
     * Devuelve la duración de la canción
     * @return la duración
     */
    public int getDuracion() {
        return duracion;
    }
}
