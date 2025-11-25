package com.acme.hotel.entity;

/// Daten eines Angestellten.
///
/// @author ...
public class Angestellter {
    private String vorname;
    private String nachname;
    private int alter;

    /// Konstruktor mit allen notwendigen Argumenten.
    ///
    /// @param vorname Der Vorname.
    /// @param nachname Der Nachname.
    /// @param alter Das Alter.
    public Angestellter(final String vorname, final String nachname, final int alter) {
        this.vorname = vorname;
        this.nachname = nachname;
        this.alter = alter;
    }

    /// Vorname ermitteln.
    ///
    /// @return Der Vorname.
    public String getVorname() {
        return vorname;
    }

    /// Vorname setzen.
    ///
    /// @param vorname Der Vorname.
    public void setVorname(final String vorname) {
        this.vorname = vorname;
    }

    /// Nachname ermitteln.
    ///
    /// @return Der Nachname.
    public String getNachname() {
        return nachname;
    }

    /// Nachname setzen.
    ///
    /// @param nachname Der Nachname.
    public void setNachname(final String nachname) {
        this.nachname = nachname;
    }

    /// Alter ermitteln.
    ///
    /// @return Das Alter.
    public int getAlter() {
        return alter;
    }

    /// Alter setzen.
    ///
    /// @param alter Das Alter.
    public void setAlter(final int alter) {
        this.alter = alter;
    }

    @Override
    public String toString() {
        return "Angestellter{" +
                "vorname='" + vorname + '\'' +
                ", nachname='" + nachname + '\'' +
                ", alter=" + alter +
                '}';
    }
}
