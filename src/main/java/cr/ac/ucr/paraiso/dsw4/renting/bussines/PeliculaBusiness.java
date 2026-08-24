package cr.ac.ucr.paraiso.dsw4.renting.bussines;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import cr.ac.ucr.paraiso.dsw4.renting.data.PeliculaData;
import cr.ac.ucr.paraiso.dsw4.renting.domain.Pelicula;

@Service
public class PeliculaBusiness {
    @Autowired
    private PeliculaData peliculaData;

    public List<Pelicula> findMoviesByTitleAndGenre(String title, String genre) {
        return peliculaData.findMoviesByTitleOrGenre(title, genre);
    }
}
