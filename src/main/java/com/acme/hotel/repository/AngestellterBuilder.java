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

/// Builder-Klasse für die Klasse [Angestellter].
@SuppressWarnings({"NullAway.Init", "NotNullFieldNotInitialized", "PMD.AtLeastOneConstructor"})
public class AngestellterBuilder {
    private String vorname;
    private String nachname;
    private int alter;

    /// Standard-Konstruktor
    private AngestellterBuilder() {
        // leer
    }

    /// Ein Builder-Objekt für die Klasse [Angestellter] bauen.
    ///
    /// @return Das Builder-Objekt.
    public static AngestellterBuilder getBuilder() {
        return new AngestellterBuilder();
    }

    /// Vorname setzen.
    ///
    /// @param vorname Der Vorname.
    /// @return Das Builder-Objekt.
    public AngestellterBuilder setVorname(final String vorname) {
        this.vorname = vorname;
        return this;
    }

    /// Nachname setzen.
    ///
    /// @param nachname Der Nachname.
    /// @return Das Builder-Objekt.
    public AngestellterBuilder setNachname(final String nachname) {
        this.nachname = nachname;
        return this;
    }

    /// Alter setzen.
    ///
    /// @param alter Das Alter.
    /// @return Das Builder-Objekt.
    public AngestellterBuilder setAlter(final int alter) {
        this.alter = alter;
        return this;
    }

    /// [Angestellter]-Objekt bauen.
    ///
    /// @return Das gebaute Angestellter-Objekt.
    public Angestellter build() {
        return new Angestellter(vorname, nachname, alter);
    }
}
