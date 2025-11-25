/*
 * Copyright (C) 2025 - present Hochschule Karlsruhe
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

/// Builder-Klasse für die Klasse [com.acme.hotel.entity.Standort].
///
/// @author <Dein Name>
@SuppressWarnings({"NullAway.Init", "NotNullFieldNotInitialized", "PMD.AtLeastOneConstructor"})
public class StandortBuilder {
    private String stadt;
    private String strasse;

    /// Standard-Konstruktor
    private StandortBuilder() {
        // leer
    }

    /// Ein Builder-Objekt für die Klasse [com.acme.hotel.entity.Standort] bauen.
    ///
    /// @return Das Builder-Objekt.
    public static StandortBuilder getBuilder() {
        return new StandortBuilder();
    }

    /// Stadt setzen.
    ///
    /// @param stadt Die Stadt.
    /// @return Builder-Objekt.
    public StandortBuilder setStadt(final String stadt) {
        this.stadt = stadt;
        return this;
    }

    /// Straße setzen.
    ///
    /// @param strasse Die Straße.
    /// @return Builder-Objekt.
    public StandortBuilder setStrasse(final String strasse) {
        this.strasse = strasse;
        return this;
    }

    /// Standort bauen.
    ///
    /// @return Standort-Objekt.
    public com.acme.hotel.entity.Standort build() {
        return new com.acme.hotel.entity.Standort(stadt, strasse);
    }
}
