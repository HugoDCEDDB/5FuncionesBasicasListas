import java.util.ArrayList;

public class Playlist {
    private String nombre;
    private ArrayList<Cancion> canciones;

    public Playlist(String nombre) {
        this.nombre = nombre;
        this.canciones = new ArrayList<Cancion>();
    }

    public void agregarCancion(Cancion c) {
        canciones.add(c);
    }

    public void mostrarPlaylist() {
        System.out.println("Playlist: " + nombre);
        for (int i = 0; i < canciones.size(); i++) {
            Cancion c = canciones.get(i);
            System.out.println("- " + c.getTitulo() + " (" + c.getArtista() + ") - " + c.getDuracion() + " s");
        }
    }

    public int getNumeroCanciones() {
        return canciones.size();
    }

    public int calcularDuracionTotal() {
        int total = 0;
        for (int i = 0; i < canciones.size(); i++) {
            Cancion c = canciones.get(i);
            total = total + c.getDuracion();
        }
        return total;
    }

    public int contarCancionesDeArtista(String artista) {
        int contador = 0;
        for (Cancion c : canciones) {
            if (c.getArtista().equals(artista)) {
                contador = contador + 1;
            }
        }
        return contador;
    }

    public Cancion buscarPorTitulo(String titulo) {
        for (Cancion c : canciones) {
            if (c.getTitulo().equals(titulo)) {
                return c;
            }
        }
        return null;
    }

    public Cancion cancionMasLarga() {
        Cancion masLarga = null;
        for (Cancion c : canciones) {
            if (masLarga == null || c.getDuracion() > masLarga.getDuracion()) {
                masLarga = c;
            }
        }
        return masLarga;
    }

    public boolean eliminarCancion(String titulo) {
        Cancion c = buscarPorTitulo(titulo);
        if (c != null) {
            canciones.remove(c);
            return true;
        }
        return false;
    }

    public void mostrarCancionesDeArtista(String artista) {
        for (Cancion c : canciones) {
            if (c.getArtista().equals(artista)) {
                System.out.println("- " + c.getTitulo());
            }
        }
    }
}
