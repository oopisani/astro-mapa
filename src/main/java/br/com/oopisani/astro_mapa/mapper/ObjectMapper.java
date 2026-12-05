package br.com.oopisani.astro_mapa.mapper;

import com.github.dozermapper.core.DozerBeanMapperBuilder;
import com.github.dozermapper.core.DozerConverter;
import com.github.dozermapper.core.Mapper;
import com.github.dozermapper.core.loader.api.BeanMappingBuilder;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

import static com.github.dozermapper.core.loader.api.FieldsMappingOptions.copyByReference;

public class ObjectMapper {


    // Mapeia Entidade <-> DTO.
    // Trocamos LocalDateTime por Instant porque o LocalDateTime descartava o 'Z' (UTC) vindo do front
    // (e o servidor registra datas no fuso de Greenwich/UTC), fazendo o navegador ler o horário como local
    // e gerar diferença de 3h. O Instant mantém o 'Z' de ponta a ponta.
    // Como o Dozer padrão (buildDefault) não suporta Instant nem consegue instanciá-lo sem construtor vazio,
    // este converter apenas repassa a referência pronta entre Entity e DTO.
    private static Mapper mapper = DozerBeanMapperBuilder.create()
            .withCustomConverter(new DozerConverter<Instant, Instant>(Instant.class, Instant.class) {
                @Override
                public Instant convertTo(Instant source, Instant destination) {
                    return source;
                }

                @Override
                public Instant convertFrom(Instant source, Instant destination) {
                    return source;
                }
            })
            .build();

    // Método que faz PARSING de Entity para DTO e de DTO para entidade
    public static <O, D> D parseObject(O origin, Class<D> destination) {
        return mapper.map(origin, destination);
    }

    // Método que faz PARSING de lista de Entity para lista de DTO e de lista de DTO para lista de entidade
    public static <O, D> List<D> parseListObjects(List<O> origin, Class<D> destination) {
        // Criar uma lista temporária para a gente retornar.
        // É uma lista de objetos convertidos
        List<D> destinationObjects = new ArrayList<D>();
        // Iteramos sobre os objs originais
        for (Object o : origin) {
            destinationObjects.add(mapper.map(o,destination));
        }
        return destinationObjects;
    }


}
