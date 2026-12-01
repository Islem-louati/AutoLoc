package tn.esprit.autoloc.autolocapi.web.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.autolocapi.service.IClientService;
import tn.esprit.autoloc.autolocapi.web.dto.ClientDTO;
import tn.esprit.autoloc.autolocapi.web.dto.ClientMapper;

import java.util.List;

@RestController
@RequestMapping("clients")
@RequiredArgsConstructor
public class ClientController {

    private final IClientService service;
    private final ClientMapper mapper;

    @GetMapping
    public List<ClientDTO> findAll() {
        return mapper.toDtoList(service.findAll());
    }

    @GetMapping("{id}")
    public ClientDTO findById(@PathVariable Long id) {
        return mapper.toDto(service.findById(id));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ClientDTO create( @Valid @RequestBody ClientDTO dto) {
        return mapper.toDto(service.create(mapper.fromDto(dto)));
    }

    @PutMapping("{id}")
    public ClientDTO update(@Valid @PathVariable Long id, @RequestBody ClientDTO dto) {
        return mapper.toDto(service.update(id, mapper.fromDto(dto)));
    }

    @DeleteMapping("{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        service.deleteById(id);
    }
}