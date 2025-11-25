package com.acme.hotel.controller;

import com.acme.hotel.entity.Angestellter;
import com.acme.hotel.entity.Hotel;
import com.acme.hotel.entity.Standort;
import java.util.List;
import java.util.UUID;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-11-14T10:29:06+0100",
    comments = "version: 1.6.3, compiler: javac, environment: Java 25 (Eclipse Adoptium)"
)
@Component
class HotelMapperImpl implements HotelMapper {

    @Override
    public Hotel toHotel(HotelDTO dto) {
        if ( dto == null ) {
            return null;
        }

        String name = null;
        int sterne = 0;

        name = dto.name();
        sterne = dto.sterne();

        UUID id = null;
        int zimmer = 0;

        Hotel hotel = new Hotel( id, name, zimmer, sterne );

        return hotel;
    }

    @Override
    public Standort toStandort(StandortDTO dto) {
        if ( dto == null ) {
            return null;
        }

        String stadt = null;
        String strasse = null;

        stadt = dto.stadt();
        strasse = dto.strasse();

        Standort standort = new Standort( stadt, strasse );

        return standort;
    }

    @Override
    public Angestellter toAngestellter(AngestellterDTO dto) {
        if ( dto == null ) {
            return null;
        }

        String vorname = null;
        String nachname = null;
        int alter = 0;

        vorname = dto.vorname();
        nachname = dto.nachname();
        alter = dto.alter();

        Angestellter angestellter = new Angestellter( vorname, nachname, alter );

        return angestellter;
    }

    @Override
    public HotelDTO toDto(Hotel hotel) {
        if ( hotel == null ) {
            return null;
        }

        String name = null;
        int sterne = 0;

        name = hotel.getName();
        sterne = hotel.getSterne();

        StandortDTO standort = null;
        List<AngestellterDTO> angestellte = null;
        List<String> ausstattung = null;

        HotelDTO hotelDTO = new HotelDTO( name, sterne, standort, angestellte, ausstattung );

        return hotelDTO;
    }
}
