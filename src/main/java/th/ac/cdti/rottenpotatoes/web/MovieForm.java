package th.ac.cdti.rottenpotatoes.web;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;
import th.ac.cdti.rottenpotatoes.domain.Movie;
import th.ac.cdti.rottenpotatoes.domain.Rating;
import th.ac.cdti.rottenpotatoes.persistence.StoredMovie;

/**
 * What the HTML form carries, validated at the boundary with Bean Validation. The domain
 * {@link Movie} still enforces the same rules in its constructor (defence in depth).
 */
public class MovieForm {

  // TODO 3.4 title ต้องมีอักขระที่ไม่ใช่ช่องว่าง
  @NotBlank
  private String title;

  // TODO 3.5 ต้องเลือก rating
  @NotNull
  private Rating rating;

  private String description;

  // TODO 3.6 ต้องมีปี
  @NotNull
  // TODO 3.7 ปีตั้งแต่ 1930
  @Min(1930)
  private Integer releaseYear;

  /**
   * Builds the domain record; call only after validation passed.
   */
  public Movie toMovie() {
    return new Movie(title, rating, description, LocalDate.of(releaseYear, 1, 1));
  }

  public String getTitle() {
    return title;
  }

  public void setTitle(String title) {
    this.title = title;
  }

  public Rating getRating() {
    return rating;
  }

  public void setRating(Rating rating) {
    this.rating = rating;
  }

  public String getDescription() {
    return description;
  }

  public void setDescription(String description) {
    this.description = description;
  }

  public Integer getReleaseYear() {
    return releaseYear;
  }

  public void setReleaseYear(Integer releaseYear) {
    this.releaseYear = releaseYear;
  }

  /**
   * Fills the form from a stored movie, for the edit page.
   */
  public static MovieForm from(StoredMovie stored) {
    MovieForm form = new MovieForm();
    form.setTitle(stored.movie().title());
    form.setRating(stored.movie().rating());
    form.setDescription(stored.movie().description());
    form.setReleaseYear(stored.movie().releaseDate().getYear());
    return form;
  }
}
