package ch.zli.m223.dto;

import jakarta.validation.constraints.NotNull;

public class AuthDto {

  @NotNull 
  private String benutzername;

  public String getBenutzername() {
    return benutzername;
  }

  public void setBenutzername(String benutzername) {
    this.benutzername = benutzername;
  }

  @NotNull
  private String passwort;

  public String getPasswort() {
    return passwort;
  }

  public void setPasswort(String passwort) {
    this.passwort = passwort;
  }


  
}
