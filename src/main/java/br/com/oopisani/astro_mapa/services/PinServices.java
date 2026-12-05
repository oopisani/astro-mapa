package br.com.oopisani.astro_mapa.services;

import br.com.oopisani.astro_mapa.controllers.PinController;
import br.com.oopisani.astro_mapa.data.dto.PinDTO;
import br.com.oopisani.astro_mapa.exception.RequiredObjectIsNullException;
import br.com.oopisani.astro_mapa.exception.ResourceNotFoundException;
import br.com.oopisani.astro_mapa.model.Pin;
import br.com.oopisani.astro_mapa.repository.PinRepository;
import org.jsoup.Jsoup;
import org.jsoup.safety.Safelist;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.awt.print.Book;
import java.time.Instant;
import java.time.LocalDateTime;
import java.util.List;

import static br.com.oopisani.astro_mapa.mapper.ObjectMapper.parseListObjects;
import static br.com.oopisani.astro_mapa.mapper.ObjectMapper.parseObject;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

@Service
public class PinServices {

    private Logger logger = LoggerFactory.getLogger(PinServices.class.getName());

    @Autowired
    PinRepository repository;

    // Método auxiliar que limpa qualquer HTML/Script do texto (evita erro se o campo vier nulo)
    private String sanitize(String texto) {
        return texto != null ? Jsoup.clean(texto, Safelist.none()) : null;
    }

    private static ResourceNotFoundException get() {
        return new ResourceNotFoundException("No records found for this ID");
    }

    public List<PinDTO> findAll() {
        logger.info("Finding all Pins!");
        // // Ordena por ID crescente para garantir ordem determinística no retorno do PostgreSQL
        var pins = parseListObjects(repository.findAll(Sort.by(Sort.Direction.ASC, "id")),
                PinDTO.class);
        pins.forEach(this::addHateoasLinks);
        return pins;
    }

    public PinDTO findById(Long id) {
        logger.info("Finding one Pin!");
        var entity = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("No records found for this ID!"));
        var dto = parseObject(entity, PinDTO.class);
        addHateoasLinks(dto);
        return dto;
    }

    public PinDTO create(PinDTO pin) {
        if(pin == null) throw new RequiredObjectIsNullException();

        logger.info("Creating one Pin!");

        var entity = parseObject(pin, Pin.class);

        // Necessário para proteger de curls que passem ID no JSON e acabem fazendo update
        entity.setId(null);
        entity.setCreatedAt(Instant.now());
        entity.setName(sanitize(entity.getName()));
        entity.setSignificantMoment(sanitize(entity.getSignificantMoment()));

        var dto = parseObject(repository.save(entity), PinDTO.class);
        addHateoasLinks(dto);
        return dto;
    }

    public PinDTO update(PinDTO pin) {
        if(pin == null) throw new RequiredObjectIsNullException();

        logger.info("Updating one Pin!");
        var entity = repository.findById(pin.getId())
                .orElseThrow(() -> new ResourceNotFoundException("No records found for this ID!"));

        entity.setCreatedAt(pin.getCreatedAt());
        entity.setEasyAccess(pin.getEasyAccess());
        entity.setSafe(pin.getSafe());
        entity.setLatitude(pin.getLatitude());
        entity.setLocationType(pin.getLocationType());
        entity.setLongitude(pin.getLongitude());
        // Limpa também caso alguém tente injetar código ao editar o Pin:
        entity.setName(sanitize(pin.getName()));
        entity.setSignificantMoment(sanitize(pin.getSignificantMoment()));
        entity.setStarVisibility(pin.getStarVisibility());
        entity.setUapSighting(pin.getUapSighting());
        entity.setUapSightingDateTime(pin.getUapSightingDateTime());
        var dto = parseObject(repository.save(entity), PinDTO.class);
        addHateoasLinks(dto);
        return dto;
    }

    public void delete(Long id) {
        logger.info("Deleting one Pin!");

        Pin entity = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("No records found for this ID"));

        repository.delete(entity);
    }

    private void addHateoasLinks(PinDTO dto) {
        dto.add(linkTo(methodOn(PinController.class).findById(dto.getId())).withSelfRel().withType("GET"));
        dto.add(linkTo(methodOn(PinController.class).findAll()).withRel("findAll").withType("GET"));
        dto.add(linkTo(methodOn(PinController.class).create(dto)).withRel("create").withType("POST"));
        dto.add(linkTo(methodOn(PinController.class).update(dto)).withRel("update").withType("PUT"));
        dto.add(linkTo(methodOn(PinController.class).delete(dto.getId())).withRel("delete").withType("DELETE"));
    }


}
