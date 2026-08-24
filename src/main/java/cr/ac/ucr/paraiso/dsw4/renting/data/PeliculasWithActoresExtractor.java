package cr.ac.ucr.paraiso.dsw4.renting.data;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.ResultSetExtractor;

import cr.ac.ucr.paraiso.dsw4.renting.domain.Actor;
import cr.ac.ucr.paraiso.dsw4.renting.domain.Genero;
import cr.ac.ucr.paraiso.dsw4.renting.domain.Pelicula;

class PeliculasWithActoresExtractor implements ResultSetExtractor<List<Pelicula>> {
    @Override
    public List<Pelicula> extractData(ResultSet rs) throws SQLException, DataAccessException {
        Map<Integer, Pelicula> map = new HashMap<Integer, Pelicula>();
        Pelicula pelicula = null;
        while (rs.next()) {
            Integer id = rs.getInt("cod_pelicula");
            pelicula = map.get(id);
            if (pelicula == null) { // new pelicula record
                pelicula = new Pelicula();
                pelicula.setPeliculaId(id);
                pelicula.setTitulo(rs.getString("titulo"));
                Genero genero = new Genero(rs.getInt("cod_genero"), rs.getString("nombre_genero"));
                pelicula.getGeneros().add(genero);
                pelicula.setSubtitulada(rs.getBoolean("subtitulada"));
                pelicula.setEstreno(rs.getBoolean("estreno"));
                map.put(id, pelicula);
            } // if
            int actorId = rs.getInt("cod_actor");
            if (actorId > 0) {
                Actor actor = new Actor();
                actor.setActorId(actorId);
                actor.setNombreActor(rs.getString("nombre_actor"));
                actor.setApellidosActor(rs.getString("apellidos_actor"));
                pelicula.getActores().add(actor);
            } // if
            // TODO Auto-generated method stub
        } // while
        return new ArrayList<Pelicula>(map.values());
    } // extractData
}