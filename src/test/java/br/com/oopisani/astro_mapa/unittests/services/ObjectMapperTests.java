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
        assertEquals(-27.6D, output.getLatitude());
        assertEquals("Praia/Litoral", output.getLocationType());
        assertEquals(-48.6D, output.getLongitude());
        assertEquals("Name0", output.getName());
        assertEquals(true, output.getSafe());
        assertEquals("Moment0", output.getSignificantMoment());
        assertEquals("Boa", output.getStarVisibility());
        assertEquals(true, output.getUapSighting());
        assertEquals(LocalDateTime.of(2026, 11, 6, 0, 0), output.getUapSightingDateTime());
        assertEquals(LocalDateTime.of(2026, 1, 2, 4, 0), output.getObservedAt());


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
        assertEquals(-27.6D, outputZero.getLatitude());
        assertEquals("Praia/Litoral", outputZero.getLocationType());
        assertEquals(-48.6D, outputZero.getLongitude());
        assertEquals("Name0", outputZero.getName());
        assertEquals(true, outputZero.getSafe());
        assertEquals("Moment0", outputZero.getSignificantMoment());
        assertEquals("Boa", outputZero.getStarVisibility());
        assertEquals(true, outputZero.getUapSighting());
        assertEquals(LocalDateTime.of(2026, 11, 6, 0, 0), outputZero.getUapSightingDateTime());
        assertEquals(LocalDateTime.of(2026, 1, 2, 4, 0), outputZero.getObservedAt());

        PinDTO outputSeven = outputList.get(7);

        assertEquals(Long.valueOf(7L), outputSeven.getId());
        assertEquals(LocalDateTime.of(2026, 1, 1, 0, 0), outputSeven.getCreatedAt());
        assertEquals(true, outputSeven.getEasyAccess());
        assertEquals(-27.6D, outputSeven.getLatitude());
        assertEquals("Praia/Litoral", outputSeven.getLocationType());
        assertEquals(-48.6D, outputSeven.getLongitude());
        assertEquals("Name7", outputSeven.getName());
        assertEquals(true, outputSeven.getSafe());
        assertEquals("Moment7", outputSeven.getSignificantMoment());
        assertEquals("Boa", outputSeven.getStarVisibility());
        assertEquals(true, outputSeven.getUapSighting());
        assertEquals(LocalDateTime.of(2026, 11, 6, 0, 0), outputSeven.getUapSightingDateTime());
        assertEquals(LocalDateTime.of(2026, 1, 2, 4, 0), outputSeven.getObservedAt());


        PinDTO outputTwelve = outputList.get(12);

        assertEquals(Long.valueOf(12L), outputTwelve.getId());
        assertEquals(LocalDateTime.of(2026, 1, 1, 0, 0), outputTwelve.getCreatedAt());
        assertEquals(true, outputTwelve.getEasyAccess());
        assertEquals(-27.6D, outputTwelve.getLatitude());
        assertEquals("Praia/Litoral", outputTwelve.getLocationType());
        assertEquals(-48.6D, outputTwelve.getLongitude());
        assertEquals("Name12", outputTwelve.getName());
        assertEquals(true, outputTwelve.getSafe());
        assertEquals("Moment12", outputTwelve.getSignificantMoment());
        assertEquals("Boa", outputTwelve.getStarVisibility());
        assertEquals(true, outputTwelve.getUapSighting());
        assertEquals(LocalDateTime.of(2026, 11, 6, 0, 0), outputTwelve.getUapSightingDateTime());
        assertEquals(LocalDateTime.of(2026, 1, 2, 4, 0), outputTwelve.getObservedAt());
    }

    // DTO PARA ENTIDADE
    @Test
    public void parseDTOToEntityTest() {
        Pin output = parseObject(inputObject.mockDTO(0), Pin.class);

        assertEquals(Long.valueOf(0L), output.getId());
        assertEquals(LocalDateTime.of(2026, 1, 1, 0, 0), output.getCreatedAt());
        assertEquals(true, output.getEasyAccess());
        assertEquals(-27.6D, output.getLatitude());
        assertEquals("Praia/Litoral", output.getLocationType());
        assertEquals(-48.6D, output.getLongitude());
        assertEquals("Name0", output.getName());
        assertEquals(true, output.getSafe());
        assertEquals("Moment0", output.getSignificantMoment());
        assertEquals("Boa", output.getStarVisibility());
        assertEquals(true, output.getUapSighting());
        assertEquals(LocalDateTime.of(2026, 11, 6, 0, 0), output.getUapSightingDateTime());
        assertEquals(LocalDateTime.of(2026, 1, 2, 4, 0), output.getObservedAt());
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
        assertEquals(-27.6D, outputZero.getLatitude());
        assertEquals("Praia/Litoral", outputZero.getLocationType());
        assertEquals(-48.6D, outputZero.getLongitude());
        assertEquals("Name0", outputZero.getName());
        assertEquals(true, outputZero.getSafe());
        assertEquals("Moment0", outputZero.getSignificantMoment());
        assertEquals("Boa", outputZero.getStarVisibility());
        assertEquals(true, outputZero.getUapSighting());
        assertEquals(LocalDateTime.of(2026, 11, 6, 0, 0), outputZero.getUapSightingDateTime());
        assertEquals(LocalDateTime.of(2026, 1, 2, 4, 0), outputZero.getObservedAt());

        Pin outputSeven = outputList.get(7);

        assertEquals(Long.valueOf(7L), outputSeven.getId());
        assertEquals(LocalDateTime.of(2026, 1, 1, 0, 0), outputSeven.getCreatedAt());
        assertEquals(true, outputSeven.getEasyAccess());
        assertEquals(-27.6D, outputSeven.getLatitude());
        assertEquals("Praia/Litoral", outputSeven.getLocationType());
        assertEquals(-48.6D, outputSeven.getLongitude());
        assertEquals("Name7", outputSeven.getName());
        assertEquals(true, outputSeven.getSafe());
        assertEquals("Moment7", outputSeven.getSignificantMoment());
        assertEquals("Boa", outputSeven.getStarVisibility());
        assertEquals(true, outputSeven.getUapSighting());
        assertEquals(LocalDateTime.of(2026, 11, 6, 0, 0), outputSeven.getUapSightingDateTime());
        assertEquals(LocalDateTime.of(2026, 1, 2, 4, 0), outputSeven.getObservedAt());

        Pin outputTwelve = outputList.get(12);

        assertEquals(Long.valueOf(12L), outputTwelve.getId());
        assertEquals(LocalDateTime.of(2026, 1, 1, 0, 0), outputTwelve.getCreatedAt());
        assertEquals(true, outputTwelve.getEasyAccess());
        assertEquals(-27.6D, outputTwelve.getLatitude());
        assertEquals("Praia/Litoral", outputTwelve.getLocationType());
        assertEquals(-48.6D, outputTwelve.getLongitude());
        assertEquals("Name12", outputTwelve.getName());
        assertEquals(true, outputTwelve.getSafe());
        assertEquals("Moment12", outputTwelve.getSignificantMoment());
        assertEquals("Boa", outputTwelve.getStarVisibility());
        assertEquals(true, outputTwelve.getUapSighting());
        assertEquals(LocalDateTime.of(2026, 11, 6, 0, 0), outputTwelve.getUapSightingDateTime());
        assertEquals(LocalDateTime.of(2026, 1, 2, 4, 0), outputTwelve.getObservedAt());
    }
}
