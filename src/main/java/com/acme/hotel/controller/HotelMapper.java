package com.acme.hotel.controller;

import com.acme.hotel.entity.Standort;
import com.acme.hotel.entity.Angestellter;
import com.acme.hotel.entity.Hotel;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import static org.mapstruct.NullValueMappingStrategy.RETURN_DEFAULT;

/// Mapper zwischen Entity-Klassen
@Mapper(nullValueIterableMappingStrategy = RETURN_DEFAULT, componentModel = "spring")
interface HotelMapper {
    /// Ein DTO-Objekt von [HotelDTO] in ein Objekt für [Hotel] konvertieren
    ///
    /// @param dto DTO-Objekt für `HotelDTO` ohne ID
    /// @return Konvertiertes `Hotel-Objekt` mit null als ID
    @Mapping(target = "id", ignore = true)
    Hotel toHotel(HotelDTO dto);

    /// Ein DTO-Objekt von [StandortDTO] in ein Objekt für [Standort] konvertieren
    ///
    /// @param dto DTO-Objekt für `StandortDTO`
    /// @return Konvertiertes `Standort`-Objekt
    Standort toStandort(StandortDTO dto);

    /// Ein DTO-Objekt von [AngestellterDTO] in ein Objekt für [Angestellter] konvertieren.
    ///
    /// @param dto DTO-Objekt für `AngestellterDTO`
    /// @return Konvertiertes `Angestellter`-Objekt
    Angestellter toAngestellter(AngestellterDTO dto);

    HotelDTO toDto(Hotel hotel);
}
