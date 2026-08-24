package cr.ac.ucr.paraiso.dsw4.renting.domain;

import java.util.ArrayList;
import java.util.List;

public class Pelicula {
    private int peliculaId; 
    private String titulo; 
    private boolean subtitulada; 
    private boolean estreno; 
    private List<Actor> actores;
    private List<Genero> generos;

    public Pelicula() {
        this.actores = new ArrayList<>();
        this.generos = new ArrayList<>();
    }

    public Pelicula(int peliculaId, String titulo, boolean subtitulada, boolean estreno, List<Actor> actores, List<Genero> generos) {
        this.peliculaId = peliculaId;
        this.titulo = titulo;
        this.subtitulada = subtitulada;
        this.estreno = estreno;
        this.actores = new ArrayList<>();
        this.generos = new ArrayList();
    }

    public int getPeliculaId() {
        return peliculaId;
    }

    public void setPeliculaId(int peliculaId) {
        this.peliculaId = peliculaId;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public boolean isSubtitulada() {
        return subtitulada;
    }

    public void setSubtitulada(boolean subtitulada) {
        this.subtitulada = subtitulada;
    }

    public boolean isEstreno() {
        return estreno;
    }

    public void setEstreno(boolean estreno) {
        this.estreno = estreno;
    }

    public List<Actor> getActores() {
        return actores;
    }

    public void setActores(List<Actor> actores) {
        this.actores = actores;
    }

    public List<Genero> getGeneros() {
        return generos;
    }

    public void setGeneros(List<Genero> generos) {
        this.generos = generos;
    } 

    
    

}