/*
 * Copyright (C) 2025 - present <Dein Name>, Hochschule Karlsruhe
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with this program.  If not, see <http://www.gnu.org/licenses/>.
 */
package com.acme.hotel.repository;

import com.acme.hotel.entity.Angestellter;
import com.acme.hotel.entity.Hotel;
import com.acme.hotel.entity.Standort;
import org.jspecify.annotations.Nullable;
import java.util.List;
import java.util.UUID;

/// Builder-Klasse für die Klasse [Hotel].
///
/// @author <Dein Name>
@SuppressWarnings({"NullAway.Init", "NotNullFieldNotInitialized", "PMD.AtLeastOneConstructor"})
public class HotelBuilder {
    @Nullable
    private UUID id;
    private String name;
    private int zimmer;
    private int sterne;

    /// Standard-Konstruktor
    private HotelBuilder() {
        // leer
    }

    /// Ein Builder-Objekt für die Klasse [Hotel] bauen.
    ///
    /// @return Das Builder-Objekt.
    public static HotelBuilder getBuilder() {
        return new HotelBuilder();
    }

    /// ID setzen.
    ///
    /// @param id Die ID.
    /// @return Das Builder-Objekt.
    public HotelBuilder setId(final UUID id) {
        this.id = id;
        return this;
    }

    /// Name setzen.
    ///
    /// @param name Der Name des Hotels.
    /// @return Das Builder-Objekt.
    public HotelBuilder setName(final String name) {
        this.name = name;
        return this;
    }

    /// Zimmeranzahl setzen.
    ///
    /// @param zimmer Die Anzahl der Zimmer.
    /// @return Das Builder-Objekt.
    public HotelBuilder setZimmer(final int zimmer) {
        this.zimmer = zimmer;
        return this;
    }

    /// Sterneanzahl setzen.
    ///
    /// @param sterne Die Anzahl der Sterne.
    /// @return Das Builder-Objekt.
    public HotelBuilder setSterne(final int sterne) {
        this.sterne = sterne;
        return this;
    }

    /// Standort setzen
    ///
    /// @param standort des Standortes
    /// @return Das Builder-Objekt
    public HotelBuilder setStandort(final Standort standort) {
        return this;
    }

    /// Angestellte setzen
    ///
    /// @param angestellte Die Angestellten
    /// @return Das Builder-Objekt
    public HotelBuilder setAngestellte(final List<Angestellter> angestellte) {
        return this;
    }



    /// Das [Hotel]-Objekt bauen.
    ///
    /// @return Das gebaute Hotel-Objekt.
    public Hotel build() {
        return new Hotel(id, name, zimmer, sterne);
    }
}
