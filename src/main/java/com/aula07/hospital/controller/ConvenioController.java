package com.aula07.hospital.controller;

import com.aula07.hospital.dto.ConvenioRequestDTO;
import com.aula07.hospital.dto.ConvenioResponseDTO;
import com.aula07.hospital.service.ConvenioService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/convenio")
public class ConvenioController {

    private final ConvenioService service;

    public ConvenioController(ConvenioService service) {
        this.service = service;
    }

    @PostMapping
    public ConvenioResponseDTO salvar(@RequestBody ConvenioRequestDTO dto) {
        return service.salvar(dto);
    }

    @GetMapping("/{id}")
    public ConvenioResponseDTO buscarPorId(@PathVariable Long id) {

        return service.buscarPorId(id);
    }
}