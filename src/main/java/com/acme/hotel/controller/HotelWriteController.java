package com.acme.hotel.controller;

import com.acme.hotel.controller.HotelDTO.OnCreate;
import com.acme.hotel.service.HotelWriteService;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.enums.ParameterIn;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.groups.Default;
import java.net.URI;
import java.util.UUID;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.stereotype.Controller;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.ErrorResponse;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import static com.acme.hotel.controller.Constants.API_PATH;
import static com.acme.hotel.controller.Constants.ID_PATTERN;
import static com.acme.hotel.controller.Constants.VERSION_1;
import static com.acme.hotel.controller.Constants.VERSION_1_EXAMPLE;
import static com.acme.hotel.controller.Constants.X_VERSION;
import static org.springframework.http.HttpStatus.BAD_REQUEST;
import static org.springframework.http.HttpStatus.UNPROCESSABLE_CONTENT;
import static org.springframework.http.ResponseEntity.created;

/// Eine Controller-Klasse bildet die REST-Schnittstelle, wobei die HTTP-Methoden, Pfade und MIME-Typen auf die
/// Methoden der Klasse abgebildet werden
@Controller
@Validated
@RequestMapping(API_PATH)
@SuppressWarnings({"ClassFanOutComplexity", "java:S1075"})
class HotelWriteController {
    private final HotelWriteService service;
    private final HotelMapper mapper;
    private final UriHelper uriHelper;
    private final StableValue<Logger> logger = StableValue.of();

    /// Konstruktor mit _package private_ für _Spring_
    ///
    /// @param service Injiziertes Service-Objekt
    /// @param mapper Injiziertes Mapper-Objekt für das Mapping von DTO-Objekten auf Entity-Objekte
    /// @param uriHelper Injiziertes Helper-Objekt, um URIs für z.B. den Header _Location_ zu bauen
    HotelWriteController(final HotelWriteService service, final HotelMapper mapper, final UriHelper uriHelper) {
        this.service = service;
        this.mapper = mapper;
        this.uriHelper = uriHelper;
    }

    /// Einen neuen Hotel-Datensatz anlegen
    ///
    /// @param hotelDTO Das Hotelobjekt aus dem eingegangenen Request-Body9
    /// @param request Das Request-Objekt, um `Location` im Response-Header zu erstellen
    /// @return Response mit Statuscode `201`
    @PostMapping(version = VERSION_1)
    @Parameter(name = X_VERSION, in = ParameterIn.HEADER, example = VERSION_1_EXAMPLE)
    ResponseEntity<Void> post(
            @RequestBody @Validated({Default.class, OnCreate.class}) final HotelDTO hotelDTO,
            final HttpServletRequest request
    ) {
        getLogger().debug("post: {}", hotelDTO);

        final var hotelInput = mapper.toHotel(hotelDTO);
        final var hotel = service.create(hotelInput);
        final var baseUri = uriHelper.getBaseUri(request).toString();
        final var location = URI.create(baseUri + '/' + hotel.getId());
        return created(location).build();
    }

    /// Einen vorhandenen Hotel-Datensatz überschreiben
    ///
    /// @param id ID des zu aktualisierenden Hotels
    /// @param hotelDTO Das Hotelobjekt aus dem eingegangenen Request-Body
    @PutMapping(path = "{id:" + ID_PATTERN + "}", version = VERSION_1)
    @Parameter(name = X_VERSION, in = ParameterIn.HEADER, example = VERSION_1_EXAMPLE)
    void put(
            @PathVariable final UUID id,
            @RequestBody @Validated final HotelDTO hotelDTO
    ) {
        getLogger().debug("put: id={}, {}", id, hotelDTO);
        final var hotelInput = mapper.toHotel(hotelDTO);
        service.update(hotelInput, id);
    }

    /// [ExceptionHandler] für [MethodArgumentNotValidException]
    ///
    /// @param ex Exception für Fehler im Request-Body bei `POST` oder `PUT` gemäß _Jakarta Validation_
    /// @return ErrorResponse mit `ProblemDetail` gemäß _RFC 9457_
    @ExceptionHandler
    ErrorResponse onConstraintViolations(final MethodArgumentNotValidException ex) {
        getLogger().debug("onConstraintViolations: {}", ex.getMessage());

        final var detailMessages = ex.getDetailMessageArguments();
        final var detail = detailMessages.length == 0 || detailMessages[1] == null
                ? "Constraint Violation"
                : ((String) detailMessages[1]).replace(", and ", ", ");
        return ErrorResponse.create(ex, UNPROCESSABLE_CONTENT, detail);
    }

    /// [ExceptionHandler] für [HttpMessageNotReadableException]
    ///
    /// @param ex Exception für den syntaktisch falschen Request-Body bei `POST` oder `PUT`
    /// @return ErrorResponse mit `ProblemDetail` gemäß _RFC 9457_
    @ExceptionHandler
    ErrorResponse onMessageNotReadable(final HttpMessageNotReadableException ex) {
        final var msg = ex.getMessage() == null ? "N/A" : ex.getMessage();
        getLogger().debug("onMessageNotReadable: {}", msg);
        return ErrorResponse.create(ex, BAD_REQUEST, msg);
    }

    private Logger getLogger() {
        return logger.orElseSet(() -> LoggerFactory.getLogger(HotelWriteController.class));
    }
}
