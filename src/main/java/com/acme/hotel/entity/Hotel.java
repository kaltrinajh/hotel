package com.acme.hotel.entity;

import java.util.Objects;
import java.util.UUID;

/// Daten eines Hotels. In DDD ist Hotel ein Aggregate Root.
/// ![Klassendiagramm](../../../../../asciidoc/Hotel.svg)
///
/// @author <Dein Name>
public class Hotel {

    private UUID id;
    private String name;
    private int zimmer;
    private int sterne;

    /// Konstruktor mit den Argumenten, u.a. für eine Builder-Klasse.
    ///
    /// @param id Die ID.
    /// @param name Der Name.
    /// @param zimmer Die Anzahl der Zimmer.
    /// @param sterne Die Anzahl der Sterne.
    @SuppressWarnings("ParameterNumber")
    public Hotel(final UUID id, final String name, final int zimmer, final int sterne) {
        this.id = id;
        this.name = name;
        this.zimmer = zimmer;
        this.sterne = sterne;
    }

    @Override
    public final boolean equals(final Object other) {
        return other instanceof Hotel hotel && Objects.equals(id, hotel.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }

    /// ID ermitteln.
    ///
    /// @return Die ID.
    public UUID getId() {
        return id;
    }

    /// ID setzen.
    ///
    /// @param id Die ID.
    public void setId(final UUID id) {
        this.id = id;
    }

    /// Name ermitteln.
    ///
    /// @return Der Name.
    public String getName() {
        return name;
    }

    /// Name setzen.
    ///
    /// @param name Der Name.
    public void setName(final String name) {
        this.name = name;
    }

    /// Zimmeranzahl ermitteln.
    ///
    /// @return Die Anzahl der Zimmer.
    public int getZimmer() {
        return zimmer;
    }

    /// Zimmeranzahl setzen.
    ///
    /// @param zimmer Die Anzahl der Zimmer.
    public void setZimmer(final int zimmer) {
        this.zimmer = zimmer;
    }

    /// Sterneanzahl ermitteln.
    ///
    /// @return Die Anzahl der Sterne.
    public int getSterne() {
        return sterne;
    }

    /// Sterneanzahl setzen.
    ///
    /// @param sterne Die Anzahl der Sterne.
    public void setSterne(final int sterne) {
        this.sterne = sterne;
    }

    @Override
    public String toString() {
        return "Hotel{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", sterne=" + sterne +
                ", zimmer=" + zimmer +
                '}';
    }
}
