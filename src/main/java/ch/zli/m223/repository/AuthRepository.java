package ch.zli.m223.repository;

import ch.zli.m223.model.ApplicationUser;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class AuthRepository implements PanacheRepository<ApplicationUser> {
  // benutzer laden
  // benutzer + passwort ausgabe

  public ApplicationUser findByBenutzername(String benutzername) {
    return find("benutzername", benutzername).firstResult();
  }
}

