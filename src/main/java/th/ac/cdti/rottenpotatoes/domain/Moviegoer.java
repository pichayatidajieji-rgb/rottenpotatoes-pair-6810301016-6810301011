package th.ac.cdti.rottenpotatoes.domain;

/**
 * Represents a moviegoer identified by name and email address.
 */
public record Moviegoer(String name, String email) {

  /**
   * Validates that name is non-empty and email contains an '@' symbol.
   */
  public Moviegoer {
    if (name.isEmpty()) {
      throw new IllegalArgumentException("Name cannot be empty");
    }

    if (!email.contains("@")) {
      throw new IllegalArgumentException("Email must contain @");
    }
  }
}