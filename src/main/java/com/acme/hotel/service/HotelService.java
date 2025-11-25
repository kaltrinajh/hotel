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
 * along with this program.  If not, see <http://www.gnu.org/licenses/>.
 */
package com.acme.hotel.service;

import com.acme.hotel.entity.Hotel;
import com.acme.hotel.repository.HotelRepository;
import java.util.Collection;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

/// Geschäftslogik für Hotels
@Service
public class HotelService {
    private final HotelRepository repo;
    private final StableValue<Logger> logger = StableValue.of();

    /// Konstruktor mit _package private_ für _Spring_.
    ///
    /// @param repo Injiziertes Repository-Objekt.
    HotelService(final HotelRepository repo) {
        this.repo = repo;
    }

    /// alle Hotels suchen
    ///
    /// @return alle gefundenen Hotels
    /// @throws NotFoundException Falls kein Hotel gefunden wurde
    public Collection<Hotel> findAll() {
        getLogger().debug("findAll");
        final var hotels = repo.findAll();
        if (hotels.isEmpty()) {
            throw new NotFoundException();
        }
        getLogger().debug("findAll: hotels={}", hotels);
        return hotels;
    }

    private Logger getLogger() {
        return logger.orElseSet(() -> LoggerFactory.getLogger(HotelService.class));
    }
}
