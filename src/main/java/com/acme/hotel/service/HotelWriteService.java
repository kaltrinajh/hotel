package com.acme.hotel.service;

import com.acme.hotel.entity.Hotel;
import com.acme.hotel.repository.HotelRepository;
import java.util.UUID;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

/// Geschäftslogik für Hotels
@Service
public class HotelWriteService {
    private final HotelRepository repo;
    private final StableValue<Logger> logger = StableValue.of();

    /// Konstruktor mit _package private_ für _Spring_
    ///
    /// @param repo Injiziertes Repository-Objekt
    HotelWriteService(final HotelRepository repo) {
        this.repo = repo;
    }

    /// Einen neues Hotel anlegen
    ///
    /// @param hotel Das Objekt des neu anzulegenden Hotels
    /// @return Das neu angelegte Hotel mit generierter ID
    public Hotel create(final Hotel hotel) {
        getLogger().debug("create: {}", hotel);

        final var hotelDB = repo.create(hotel);
        getLogger().debug("create: {}", hotelDB);
        return hotelDB;
    }

    /// Einen vorhandenes Hotel aktualisieren
    ///
    /// @param hotel Das Objekt mit den neuen Daten (ohne ID)
    /// @param id ID des zu aktualisierenden Hotels
    /// @throws NotFoundException Kein Hotel zur ID vorhanden
    public void update(final Hotel hotel, final UUID id) {
        getLogger().debug("update: {}", hotel);
        getLogger().debug("update: id={}", id);

        final var hotelDb = repo.findById(id);
        if (hotelDb == null) {
            throw new NotFoundException();
        }

        hotel.setId(id);
        repo.update(hotel);
    }

    private Logger getLogger() {
        return logger.orElseSet(() -> LoggerFactory.getLogger(HotelService.class));
    }
}
