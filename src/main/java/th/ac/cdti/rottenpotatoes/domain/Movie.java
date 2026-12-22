package th.ac.cdti.rottenpotatoes.domain;

import java.time.LocalDate;
import java.util.Objects;

/**
 * Represents a movie with title, rating, description, and release date.
 */
public record Movie(String title, Rating rating, String description, LocalDate releaseDate)
    implements Comparable<Movie> {

  /**
   * Validates and normalizes movie fields upon construction.
   */
  public Movie {
    Objects.requireNonNull(title, "title");
    //Objects.requireNonNull(rating, "rating");
    Objects.requireNonNull(releaseDate, "releaseDate");

    if (title.isBlank()) {
      throw new IllegalArgumentException("title must not be blank");
    }
    if (releaseDate.getYear() < 1930) {
      throw new IllegalArgumentException("release year must be 1930 or later");
    }
    if (!ReleasePolicy.isAllowed(releaseDate, rating)) {
      throw new IllegalArgumentException("movie release policy violated");
    }
    title = title.strip();
    description = description == null ? "" : description;
  }

  @Override
  public int compareTo(Movie other) {
    return title.compareToIgnoreCase(other.title);
  }
}
