package th.ac.cdti.rottenpotatoes.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.assertj.core.api.Assertions.catchThrowable;

import java.time.LocalDate;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

/** Tests for Movie validation, ordering, and release-policy boundaries. */
class MovieTest {

  @Test
  void stripsSpacesAroundTheTitle() {
    Movie movie = new Movie("  Aladdin  ", Rating.G, "", LocalDate.of(1992, 11, 25));
    assertThat(movie.title()).isEqualTo("Aladdin");
  }

  @Test
  void rejectsBlankTitle() {
    assertThatThrownBy(() -> new Movie("   ", Rating.G, "", LocalDate.of(1992, 11, 25)))
        .isInstanceOf(IllegalArgumentException.class).hasMessageContaining("title");
  }

  @Test
  void rejectsReleaseBefore1930() {
    assertThatThrownBy(() -> new Movie("Metropolis", Rating.G, "", LocalDate.of(1927, 1, 10)))
        .isInstanceOf(IllegalArgumentException.class).hasMessageContaining("1930");
  }

  @Test
  void ordersByTitleIgnoringCase() {
    Movie a = new Movie("aladdin", Rating.G, "", LocalDate.of(1992, 11, 25));
    Movie b = new Movie("Beauty and the Beast", Rating.G, "", LocalDate.of(1991, 11, 22));
    assertThat(a).isLessThan(b);
  }

  @Test
  void acceptsReleaseIn1930() {
    Movie movie = new Movie("Animal Crackers", Rating.G, "",
        LocalDate.of(1930, 8, 23));

    assertThat(movie).isNotNull();
  }

  @Test
  void allowsUnratedMovieBeforeMpaaStart() {
    Movie movie = new Movie("Old Movie", null, "",
        LocalDate.of(1968, 10, 31));

    assertThat(movie).isNotNull();
  }

  @Test
  void rejectsUnratedMovieOnMpaaStart() {
    assertThatThrownBy(() -> new Movie("New Movie", null, "",
        LocalDate.of(1968, 11, 1)))
        .isInstanceOf(IllegalArgumentException.class);
  }

  @Test
  void allowsRatedMovieOnMpaaStart() {
    Movie movie = new Movie("Rated Movie", Rating.G, "",
        LocalDate.of(1968, 11, 1));

    assertThat(movie).isNotNull();
  }

  /** Release-year boundary of Movie as a table: the exception a release date causes, or null. */
  @ParameterizedTest(name = "released {0} -> {1}")
  @CsvSource(delimiter = '|', value = {
      "1929-12-31 | java.lang.IllegalArgumentException: release year must be 1930 or later",
      "1930-01-01 | null",
      "1930-12-31 | null"
  })
  void releaseYearBoundary(LocalDate releaseDate, String outcome) {
    Throwable thrown = catchThrowable(() -> new Movie("Boundary", Rating.G, "", releaseDate));
    assertThat(String.valueOf(thrown)).isEqualTo(outcome);
  }
}