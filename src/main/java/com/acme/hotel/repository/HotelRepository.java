package com.acme.hotel.repository;

import com.acme.hotel.entity.Hotel;
import java.util.Collection;
import java.util.Objects;
import java.util.UUID;
import java.util.stream.IntStream;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Repository;
import static com.acme.hotel.repository.MockDB.HOTELS;
import static java.util.UUID.randomUUID;

/// Repository für den DB-Zugriff bei Hotels
@Repository
@SuppressWarnings("PMD.UseEnumCollections")
public class HotelRepository {
    private final StableValue<Logger> logger = StableValue.of();

    /// Konstruktor mit _package private_ für Spring
    HotelRepository() {
        // leerer Konstruktor fuer Spring
    }

    /// Ein Hotel anhand seiner ID suchen
    /// ```
    /// SELECT *
    /// FROM   hotel
    /// WHERE  id = ...
    /// ```
    ///
    /// @param id Die Id des gesuchten Hotels
    /// @return Gefundenes Hotel oder null
    @Nullable
    public Hotel findById(final UUID id) {
        getLogger().debug("findById: id={}", id);
        final var result = HOTELS.stream()
                .filter(hotel -> Objects.equals(hotel.getId(), id))
                .findFirst()
                .orElse(null);
        getLogger().debug("findById: result={}", result);
        return result;
    }

    /// Alle Hotels als Collection ermitteln
    /// ```
    /// SELECT *
    /// FROM   hotel
    /// ```
    ///
    /// @return Alle Hotels
    public Collection<Hotel> findAll() {
        return HOTELS;
    }

    /// Ein neues Hotel anlegen
    /// ```
    /// INSERT INTO hotel
    /// VALUES ...
    /// ```
    ///
    /// @param hotel Das Objekt des neu anzulegenden Hotels
    /// @return Das neu angelegte Hotel mit generierter ID
    public Hotel create(final Hotel hotel) {
        getLogger().debug("create: {}", hotel);
        hotel.setId(randomUUID());
        HOTELS.add(hotel);
        getLogger().debug("create: hotel={}", hotel);
        return hotel;
    }

    /// Ein vorhandenes Hotel aktualisiere.
    /// ```
    /// UPDATE hotel
    /// SET    ...
    /// ```
    ///
    /// @param hotel Das Objekt mit den neuen Daten
    public void update(final Hotel hotel) {
        getLogger().debug("update: {}", hotel);
        final var index = IntStream
                .range(0, HOTELS.size())
                .filter(i -> Objects.equals(HOTELS.get(i).getId(), hotel.getId()))
                .findFirst();
        getLogger().trace("update: index={}", index);
        if (index.isEmpty()) {
            return;
        }
        HOTELS.set(index.getAsInt(), hotel);
        getLogger().debug("update: hotel={}", hotel);
    }

    private Logger getLogger() {
        return logger.orElseSet(() -> LoggerFactory.getLogger(HotelRepository.class));
    }
}
