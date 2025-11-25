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

import com.acme.hotel.entity.Hotel;
import com.acme.hotel.service.HotelService;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import static com.acme.hotel.controller.Constants.API_PATH;
import static org.springframework.http.HttpStatus.OK;

/// Controller für Hotel
@Controller
@RequestMapping(API_PATH)
public class HotelGetController {
    private final HotelService service;
    private final HotelMapper mapper;
    private final Logger logger = LoggerFactory.getLogger(HotelGetController.class);

    /// Konstruktor mit _package private_ für Spring.
    ///
    /// @param service Injiziertes Service-Objekt.
    /// @param mapper Mapper
    HotelGetController(final HotelService service, final HotelMapper mapper) {
        this.service = service;
        this.mapper = mapper;
    }

    /// Alle Hotels abrufen.
    ///
    /// @return Response mit Statuscode `200` und Liste der Hotels als DTOs.
    @GetMapping
    ResponseEntity<List<Object>> findAll() {
        logger.debug("findAll");
        final Collection<Hotel> hotels = service.findAll();
        final var dtoList = hotels.stream()
                .map(mapper::toDto)
                .toList();
        return ResponseEntity.status(OK).body(Collections.singletonList(dtoList));
    }
}
