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
package com.acme.hotel.controller;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import java.util.List;
import org.jspecify.annotations.Nullable;
import org.hibernate.validator.constraints.UniqueElements;

/// ValueObject für das Neuanlegen und Ändern eines Hotels.
/// Beim Lesen wird eine separate Model-Klasse für die Ausgabe verwendet.
///
/// @author <Dein Name>
/// @param name Name des Hotels.
/// @param sterne Anzahl der Sterne (1–5).
/// @param standort Der Standort des Hotels.
/// @param angestellte Die Angestellten des Hotels.
/// @param ausstattung Liste von Ausstattungsmerkmalen.
@SuppressWarnings("RecordComponentNumber")
record HotelDTO(
        @NotBlank
        @Pattern(regexp = NAME_PATTERN)
        String name,

        @Min(MIN_STERNE)
        @Max(MAX_STERNE)
        int sterne,

        @Valid
        @NotNull(groups = OnCreate.class)
        StandortDTO standort,

        @Nullable
        List<@Valid AngestellterDTO> angestellte,

        @UniqueElements
        @Nullable
        @Size(max = 10)
        List<@NotBlank String> ausstattung
) {
    /// Muster für einen gültigen Hotelnamen (erster Buchstabe groß, erlaubt Leer- und Bindestriche).
    public static final String NAME_PATTERN = "^[A-ZÄÖÜ][a-zäöüßA-ZÄÖÜ\\s-]+$";

    /// Kleinster Wert für die Sternebewertung.
    public static final long MIN_STERNE = 1L;

    /// Größter Wert für die Sternebewertung.
    public static final long MAX_STERNE = 5L;

    /// Marker-Interface für _Jakarta Validation_: zusätzliche Validierung beim Neuanlegen.
    interface OnCreate {
    }
}
