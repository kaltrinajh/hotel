/*
 * Copyright (C) 2025 - Hochschule Karlsruhe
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
 * along with this program.  If not, see <https://www.gnu.org/licenses/>.
 */
package com.acme.hotel.controller;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

/// Value Object für den Standort eines Hotels.
///
/// @param stadt Stadtname.
/// @param strasse Straßenname.
record StandortDTO(
        @NotBlank
        @Pattern(regexp = STADT_PATTERN)
        String stadt,

        @NotBlank
        String strasse
) {
    /// Regulärer Ausdruck für eine gültige Stadtbezeichnung (erster Buchstabe groß, Rest klein).
    public static final String STADT_PATTERN = "[A-ZÄÖÜ][a-zäöüß]+(?:[-\\s][A-ZÄÖÜ][a-zäöüß]+)*";
}
