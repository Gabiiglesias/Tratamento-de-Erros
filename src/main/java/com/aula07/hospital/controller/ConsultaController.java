package com.aula07.hospital.controller;

import com.aula07.hospital.dto.ConsultaRequestDTO;
import com.aula07.hospital.dto.ConsultaResponseDTO;
import com.aula07.hospital.service.ConsultaService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/consulta")
public class ConsultaController {

    private final ConsultaService service;

    public ConsultaController(ConsultaService service) {
        this.service = service;
    }

    @PostMapping
    public ConsultaResponseDTO salvar(@RequestBody ConsultaRequestDTO dto) {
        return service.salvar(dto);
    }

    @GetMapping("/{id}")
    public ConsultaResponseDTO buscarPorId(@PathVariable Long id) {

        return service.buscarPorId(id);
    }
}