package br.com.oopisani.astro_mapa.unittests.mapper.mocks;

import br.com.oopisani.astro_mapa.data.dto.PinDTO;
import br.com.oopisani.astro_mapa.model.Pin;

import java.awt.print.Book;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class MockPin {

    public Pin mockEntity() {
        return mockEntity(0);
    }

    public PinDTO mockDTO() {
        return mockDTO(0);
    }

    public List<Pin> mockEntityList() {
        List<Pin> pins  = new ArrayList<Pin>();
        for (int i = 0; i < 14; i++) {
            pins.add(mockEntity(i));
        }
        return pins;
    }

    public List<PinDTO> mockDTOList() {
        List<PinDTO> pins = new ArrayList<>();
        for (int i = 0; i < 14; i++) {
            pins.add(mockDTO(i));
        }
        return pins;
    }

    public Pin mockEntity(Integer number) {
        // instância
        Pin pin = new Pin();
        // seta atributos
        pin.setId(number.longValue());
        pin.setCreatedAt(LocalDateTime.of(2026, 1, 1, 0, 0));
        // alterado: dentro do Brasil (-33.75 a 5.27)
        pin.setLatitude((-27.6D));
        pin.setEasyAccess(true);
        // alterado: sem "+ number", valor exato do @Pattern
        pin.setLocationType("Praia/Litoral");
        pin.setLongitude((-48.6D));
        pin.setName("Name" + number);
        pin.setSafe(true);
        pin.setSignificantMoment("Moment" + number);
        // alterado: sem "+ number", valor exato do @Pattern
        pin.setStarVisibility("Boa");
        pin.setUapSighting(true);
        pin.setObservedAt(LocalDateTime.of(2026, 1, 2, 4, 0));
        pin.setUapSightingDateTime(LocalDateTime.of(2026, 11, 6, 0, 0));
        return pin;
    }

    public PinDTO mockDTO(Integer number) {
        // instância
        PinDTO pin = new PinDTO();
        // seta atributos
        pin.setId(number.longValue());
        // CREATEDAT, EASYACESS, LATITUDE = REPOR NOS OUTROS.
        // alterado: sem "+ number", valor exato do @Pattern
        pin.setLocationType("Praia/Litoral");
        pin.setLatitude((-27.6D));
        pin.setLongitude((-48.6D));
        pin.setEasyAccess(true);
        pin.setName("Name" + number);
        pin.setSafe(true);
        pin.setSignificantMoment("Moment" + number);
        pin.setStarVisibility("Boa");
        pin.setUapSighting(true);
        pin.setObservedAt(LocalDateTime.of(2026, 1, 2, 4, 0));
        pin.setUapSightingDateTime(LocalDateTime.of(2026, 11, 6, 0, 0));
        return pin;
    }



}
