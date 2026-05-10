package com.aula07.hospital.controller;

import com.aula07.hospital.dto.ReceitaRequestDTO;
import com.aula07.hospital.dto.ReceitaResponseDTO;
import com.aula07.hospital.service.ReceitaService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/receita")
public class ReceitaController {

    private final ReceitaService service;

    public ReceitaController(ReceitaService service) {
        this.service = service;
    }

    @PostMapping
    public ReceitaResponseDTO salvar(@RequestBody ReceitaRequestDTO dto) {

        return service.salvar(dto);
    }

    @GetMapping("/{id}")
    public ReceitaResponseDTO buscarPorId(@PathVariable Long id) {

        return service.buscarPorId(id);
    }
}