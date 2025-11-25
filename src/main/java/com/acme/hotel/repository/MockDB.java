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
package com.acme.hotel.repository;

import com.acme.hotel.entity.Hotel;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URL;
import java.util.Currency;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import static java.util.Locale.GERMANY;

/// Emulation der Datenbasis für persistente Kunden.
///
/// @author [Jürgen Zimmermann](mailto:Juergen.Zimmermann@h-ka.de)
@SuppressWarnings({"UtilityClassCanBeEnum", "UtilityClass", "MagicNumber", "RedundantSuppression", "java:S1192"})
final class MockDB {
    /// Liste der Hotels zur Emulation der DB
    @SuppressWarnings("StaticCollection")
    static final List<Hotel> HOTELS;

    static {
        final var currencyGermany = Currency.getInstance(GERMANY);
        // Helper-Methoden ab Java 9: List.of(), Set.of, Map.of, Stream.of
        // List.of() baut eine unveraenderliche Liste: kein Einfuegen, Aendern, Loeschen
        HOTELS = Stream.of(
            HotelBuilder.getBuilder()
                .setId(UUID.fromString("00000000-0000-0000-0000-000000000000"))
                .setName("Bürgenstock")
                .setZimmer(250)
                .setSterne(5)
                .setAngestellte(Stream.of(
                    AngestellterBuilder.getBuilder().setVorname("Kaltrina").setNachname("Jashari").setAlter(21).build()
                ).collect(Collectors.toList())) // NOSONAR
                .setStandort(StandortBuilder.getBuilder().setStadt("Luzern").setStrasse("Bürgenstock 19").build())
                .build(),
                HotelBuilder.getBuilder()
                        .setId(UUID.fromString("00000000-0000-0000-0000-000000000000"))
                        .setName("Bürgenstock")
                        .setZimmer(250)
                        .setSterne(5)
                        .setAngestellte(Stream.of(
                                AngestellterBuilder.getBuilder().setVorname("Kaltrina").setNachname("Jashari").setAlter(21).build()
                        ).collect(Collectors.toList())) // NOSONAR
                        .setStandort(StandortBuilder.getBuilder().setStadt("Luzern").setStrasse("Bürgenstock 19").build())
                        .build()
        ).collect(Collectors.toList());
    }

    private MockDB() {
    }

    private static URL buildURL(final String url) {
        try {
            return URI.create(url).toURL();
        } catch (final MalformedURLException e) {
            throw new IllegalArgumentException(e);
        }
    }
}
