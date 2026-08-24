package cr.ac.ucr.paraiso.dsw4.renting.data;

import java.util.List;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import cr.ac.ucr.paraiso.dsw4.renting.domain.Pelicula;

@Repository
public class PeliculaData {
    @Autowired
    private JdbcTemplate jdbcTemplate; 

    @Autowired
    private DataSource dataSource;

    public List<Pelicula> findMoviesByTitleOrGenre(String title, String genre){
        String sqlSelect = """
                SELECT
                    p.pelicula_id,
                    p.titulo,
                    p.genero_id,
                    g.nombre_genero,
                    p.subtitulada,
                    p.estreno,
                    pa.actor_id,
                    a.nombre_actor,
                    a.apellidos_actor
                FROM Pelicula p
                INNER JOIN Genero g
                    ON p.genero_id = g.genero_id
                LEFT JOIN PeliculaActor pa
                    ON p.pelicula_id = pa.pelicula_id
                LEFT JOIN Actor a
                    ON pa.actor_id = a.actor_id
                WHERE LOWER(p.titulo) LIKE ?
                or LOWER(g.nombre_genero) LIKE ?
                """;
             title = title.toLowerCase();
             genre = genre.toLowerCase();
            String titleLike = (title == null || title=="" ? "" : "%" + title.trim() + "%");
            String genreLike = (genre == null || genre=="" ? "" : "%" + genre.trim() + "%");
            // Pasamos el SQL, la instancia del extractor y los parámetros
                return jdbcTemplate.query(
                    sqlSelect,
                    new PeliculasWithActoresExtractor(),
                    titleLike,
                    genreLike
                );

    }




}
