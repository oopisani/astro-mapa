package br.com.oopisani.astro_mapa.controllers;

import br.com.oopisani.astro_mapa.controllers.docs.PinControllerDocs;
import br.com.oopisani.astro_mapa.data.dto.PinDTO;
import br.com.oopisani.astro_mapa.exception.RequiredObjectIsNullException;
import br.com.oopisani.astro_mapa.services.PinServices;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/pins")
public class PinController implements PinControllerDocs {

    @Autowired
    private PinServices service;


//    @GetMapping(value = "/{id}",
//            produces = {MediaType.APPLICATION_JSON_VALUE,
//                    MediaType.APPLICATION_XML_VALUE,
//                    MediaType.APPLICATION_YAML_VALUE})

    @Override
    public PinDTO findById(@PathVariable("id") Long id) {
        return service.findById(id);
    }
    //"""""""""""""""""""""""""""""""""""""""""""""""""""""""""""""""""""""""""""""""""""""""""""""""""

    // GetMapping é um alias para ex @RequestMapping(method = RequestMethod.POST
//    @GetMapping(produces = {
//            MediaType.APPLICATION_JSON_VALUE,
//            MediaType.APPLICATION_XML_VALUE,
//            MediaType.APPLICATION_YAML_VALUE})


    @Override
    public List<PinDTO> findAll() {
        return service.findAll();
    }

    //"""""""""""""""""""""""""""""""""""""""""""""""""""""""""""""""""""""""""""""""""""""""""""""""""

    // Não precisamos mais do value pois esse parâmetro do create é passado através do BODY
//    @PostMapping(produces = {MediaType.APPLICATION_JSON_VALUE,
//            MediaType.APPLICATION_XML_VALUE,
//            MediaType.APPLICATION_YAML_VALUE},
//            consumes = {MediaType.APPLICATION_JSON_VALUE,
//                    MediaType.APPLICATION_XML_VALUE,
//                    MediaType.APPLICATION_YAML_VALUE})


    // @Valid = antes de executar a primeira linha do método create() para tudo, abre o PinDTO e confere se cada
    // campo do JSON obedece às anotações que estão lá dentro
    @Override
    public PinDTO create(@Valid @RequestBody PinDTO pin) {
        return service.create(pin);
    }

    //"""""""""""""""""""""""""""""""""""""""""""""""""""""""""""""""""""""""""""""""""""""""""""""""""

//    @PutMapping(produces = {MediaType.APPLICATION_JSON_VALUE,
//            MediaType.APPLICATION_XML_VALUE,
//            MediaType.APPLICATION_YAML_VALUE},
//            consumes = {MediaType.APPLICATION_JSON_VALUE,
//                    MediaType.APPLICATION_XML_VALUE,
//                    MediaType.APPLICATION_YAML_VALUE})


    @Override
    public PinDTO update(@Valid @RequestBody PinDTO pin) {
        // Como no PUT o id não vai na URL e sim dentro do JSON, garantimos que se alguém
        // mandar JSON sem id, ele não quebre!
        if (pin.getId() == null) {
            throw new RequiredObjectIsNullException();

        }
        return service.update(pin);
    }

    //"""""""""""""""""""""""""""""""""""""""""""""""""""""""""""""""""""""""""""""""""""""""""""""""""


//    @DeleteMapping(value = "/{id}")

    @Override
    public ResponseEntity<?> delete(@PathVariable("id") Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }


}
