package br.com.oopisani.astro_mapa.unittests.services;

import br.com.oopisani.astro_mapa.data.dto.PinDTO;
import br.com.oopisani.astro_mapa.model.Pin;
import br.com.oopisani.astro_mapa.unittests.mapper.mocks.MockPin;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.List;

import static br.com.oopisani.astro_mapa.mapper.ObjectMapper.parseListObjects;
import static br.com.oopisani.astro_mapa.mapper.ObjectMapper.parseObject;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class ObjectMapperTests {

    // Declara
    MockPin inputObject;

    @BeforeEach
    public void setUp() {
        // Mocka Instância de Obj
        inputObject = new MockPin();
    }

    // ENTIDADE PARA DTO
    @Test
    public void parseEntityToDTOTest() {

        // Passa uma entity e converte para DTO
        PinDTO output = parseObject(inputObject.mockEntity(0), PinDTO.class);

        assertEquals(Long.valueOf(0L), output.getId());
        assertEquals(LocalDateTime.of(2026, 1, 1, 0, 0), output.getCreatedAt());
        assertEquals(true, output.getEasyAccess());
        assertEquals(25D, output.getLatitude());
        assertEquals("Praia0", output.getLocationType());
        assertEquals(25D, output.getLongitude());
        assertEquals("Name0", output.getName());
        assertEquals(true, output.getSafe());
        assertEquals("Moment0", output.getSignificantMoment());
        assertEquals("Visibility0", output.getStarVisibility());
        assertEquals(true, output.getUapSighting());
        assertEquals(LocalDateTime.of(2026, 11, 6, 0, 0), output.getUapSightingDateTime());


    }
    // ENTIDADE lista PARA DTO
    @Test
    public void parseEntityListToDTOListTest() {
        // Passa uma entity e converte para DTO
        List<PinDTO> outputList = parseListObjects(inputObject.mockEntityList(), PinDTO.class);
        PinDTO outputZero = outputList.get(0);

        assertEquals(Long.valueOf(0L), outputZero.getId());
        assertEquals(LocalDateTime.of(2026, 1, 1, 0, 0), outputZero.getCreatedAt());
        assertEquals(true, outputZero.getEasyAccess());
        assertEquals(25D, outputZero.getLatitude());
        assertEquals("Praia0", outputZero.getLocationType());
        assertEquals(25D, outputZero.getLongitude());
        assertEquals("Name0", outputZero.getName());
        assertEquals(true, outputZero.getSafe());
        assertEquals("Moment0", outputZero.getSignificantMoment());
        assertEquals("Visibility0", outputZero.getStarVisibility());
        assertEquals(true, outputZero.getUapSighting());
        assertEquals(LocalDateTime.of(2026, 11, 6, 0, 0), outputZero.getUapSightingDateTime());

        PinDTO outputSeven = outputList.get(7);

        assertEquals(Long.valueOf(7L), outputSeven.getId());
        assertEquals(LocalDateTime.of(2026, 1, 1, 0, 0), outputSeven.getCreatedAt());
        assertEquals(true, outputSeven.getEasyAccess());
        assertEquals(25D, outputSeven.getLatitude());
        assertEquals("Praia7", outputSeven.getLocationType());
        assertEquals(25D, outputSeven.getLongitude());
        assertEquals("Name7", outputSeven.getName());
        assertEquals(true, outputSeven.getSafe());
        assertEquals("Moment7", outputSeven.getSignificantMoment());
        assertEquals("Visibility7", outputSeven.getStarVisibility());
        assertEquals(true, outputSeven.getUapSighting());
        assertEquals(LocalDateTime.of(2026, 11, 6, 0, 0), outputSeven.getUapSightingDateTime());


        PinDTO outputTwelve = outputList.get(12);

        assertEquals(Long.valueOf(12L), outputTwelve.getId());
        assertEquals(LocalDateTime.of(2026, 1, 1, 0, 0), outputTwelve.getCreatedAt());
        assertEquals(true, outputTwelve.getEasyAccess());
        assertEquals(25D, outputTwelve.getLatitude());
        assertEquals("Praia12", outputTwelve.getLocationType());
        assertEquals(25D, outputTwelve.getLongitude());
        assertEquals("Name12", outputTwelve.getName());
        assertEquals(true, outputTwelve.getSafe());
        assertEquals("Moment12", outputTwelve.getSignificantMoment());
        assertEquals("Visibility12", outputTwelve.getStarVisibility());
        assertEquals(true, outputTwelve.getUapSighting());
        assertEquals(LocalDateTime.of(2026, 11, 6, 0, 0), outputTwelve.getUapSightingDateTime());
    }

    // DTO PARA ENTIDADE
    @Test
    public void parseDTOToEntityTest() {
        Pin output = parseObject(inputObject.mockDTO(0), Pin.class);

        assertEquals(Long.valueOf(0L), output.getId());
        assertEquals(LocalDateTime.of(2026, 1, 1, 0, 0), output.getCreatedAt());
        assertEquals(true, output.getEasyAccess());
        assertEquals(25D, output.getLatitude());
        assertEquals("Praia0", output.getLocationType());
        assertEquals(25D, output.getLongitude());
        assertEquals("Name0", output.getName());
        assertEquals(true, output.getSafe());
        assertEquals("Moment0", output.getSignificantMoment());
        assertEquals("Visibility0", output.getStarVisibility());
        assertEquals(true, output.getUapSighting());
        assertEquals(LocalDateTime.of(2026, 11, 6, 0, 0), output.getUapSightingDateTime());
    }

    // DTO LISTA PARA ENTIDADE
    @Test
    public void parserDTOListToEntityListTest() {
        // Passa uma entity e converte para DTO
        List<Pin> outputList = parseListObjects(inputObject.mockDTOList(), Pin.class);
        Pin outputZero = outputList.getFirst();

        assertEquals(Long.valueOf(0L), outputZero.getId());
        assertEquals(LocalDateTime.of(2026, 1, 1, 0, 0), outputZero.getCreatedAt());
        assertEquals(true, outputZero.getEasyAccess());
        assertEquals(25D, outputZero.getLatitude());
        assertEquals("Praia0", outputZero.getLocationType());
        assertEquals(25D, outputZero.getLongitude());
        assertEquals("Name0", outputZero.getName());
        assertEquals(true, outputZero.getSafe());
        assertEquals("Moment0", outputZero.getSignificantMoment());
        assertEquals("Visibility0", outputZero.getStarVisibility());
        assertEquals(true, outputZero.getUapSighting());
        assertEquals(LocalDateTime.of(2026, 11, 6, 0, 0), outputZero.getUapSightingDateTime());

        Pin outputSeven = outputList.get(7);

        assertEquals(Long.valueOf(7L), outputSeven.getId());
        assertEquals(LocalDateTime.of(2026, 1, 1, 0, 0), outputSeven.getCreatedAt());
        assertEquals(true, outputSeven.getEasyAccess());
        assertEquals(25D, outputSeven.getLatitude());
        assertEquals("Praia7", outputSeven.getLocationType());
        assertEquals(25D, outputSeven.getLongitude());
        assertEquals("Name7", outputSeven.getName());
        assertEquals(true, outputSeven.getSafe());
        assertEquals("Moment7", outputSeven.getSignificantMoment());
        assertEquals("Visibility7", outputSeven.getStarVisibility());
        assertEquals(true, outputSeven.getUapSighting());
        assertEquals(LocalDateTime.of(2026, 11, 6, 0, 0), outputSeven.getUapSightingDateTime());

        Pin outputTwelve = outputList.get(12);

        assertEquals(Long.valueOf(12L), outputTwelve.getId());
        assertEquals(LocalDateTime.of(2026, 1, 1, 0, 0), outputTwelve.getCreatedAt());
        assertEquals(true, outputTwelve.getEasyAccess());
        assertEquals(25D, outputTwelve.getLatitude());
        assertEquals("Praia12", outputTwelve.getLocationType());
        assertEquals(25D, outputTwelve.getLongitude());
        assertEquals("Name12", outputTwelve.getName());
        assertEquals(true, outputTwelve.getSafe());
        assertEquals("Moment12", outputTwelve.getSignificantMoment());
        assertEquals("Visibility12", outputTwelve.getStarVisibility());
        assertEquals(true, outputTwelve.getUapSighting());
        assertEquals(LocalDateTime.of(2026, 11, 6, 0, 0), outputTwelve.getUapSightingDateTime());
    }
}
