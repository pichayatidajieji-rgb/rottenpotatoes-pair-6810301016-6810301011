package th.ac.cdti.rottenpotatoes.web;

import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import th.ac.cdti.rottenpotatoes.persistence.StoredMovie;
import th.ac.cdti.rottenpotatoes.service.MovieService;

@RestController
@RequestMapping("/api/movies")
class MoviesApiController {

    private final MovieService movies;

    MoviesApiController(MovieService movies) {
        this.movies = movies;
    }

    @GetMapping
    List<StoredMovie> index() {
        return movies.all();
    }

    @GetMapping("/{id}")
    StoredMovie show(@PathVariable long id) {
        return movies.get(id);
    }
}
