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
 * along with this program.  If not, see <https://www.gnu.org/licenses/>.
 */
package com.acme.hotel.controller;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

/// ValueObject für das Neuanlegen und Ändern eines neuen Angestellten
///
/// @param vorname Vorname
/// @param nachname Nachname
/// @param alter Alter
record AngestellterDTO(
        @NotBlank
        String vorname,

        @NotBlank
        String nachname,

        @NotNull
        @Min(MIN)
        @Max(MAX)
        int alter
) {
    public static final int MIN = 18;
    public static final int MAX = 64;
}
