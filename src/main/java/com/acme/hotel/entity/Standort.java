/*
 * Copyright (C) 2022 - present Juergen Zimmermann, Hochschule Karlsruhe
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
package com.acme.hotel.entity;

/// Adressdaten zu einem Kunden.
///
/// @author [Jürgen Zimmermann](mailto:Juergen.Zimmermann@h-ka.de)
@SuppressWarnings("RequireEmptyLineBeforeBlockTagGroup")
public class Standort {
    private String stadt;
    private String strasse;

    /// Konstruktor mit allen notwendigen Argumenten.
    /// @param stadt Die Stadt.
    /// @param strasse Der Strasse.
    // <Alt><Enter> um die Builder-Klasse zu generieren
    public Standort(final String stadt, final String strasse) {
        this.stadt = stadt;
        this.strasse = strasse;
    }

    /// Stadt ermitteln.
    /// @return Die Stadt.
    public String getStadt() {
        return stadt;
    }

    /// Die Stadt setzen.
    /// @param stadt Die Stadt.
    public void setStadt(final String stadt) {
        this.stadt = stadt;
    }

    /// Die Strasse ermitteln.
    /// @return Die Strasse.
    public String getStrasse() {
        return strasse;
    }

    /// Die Strasse setzen.
    /// @param strasse Die Strasse.
    public void setStrasse(final String strasse) {
        this.strasse = strasse;
    }

    @Override
    public String toString() {
        return "Standort{" + "stadt='" + stadt + '\'' + ", strasse='" + strasse + '\'' + '}';
    }
}
