package com.aula07.hospital.controller;

import com.aula07.hospital.dto.ProntuarioRequestDTO;
import com.aula07.hospital.dto.ProntuarioResponseDTO;
import com.aula07.hospital.service.ProntuarioService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/prontuario")
public class ProntuarioController {

    private final ProntuarioService service;

    public ProntuarioController(ProntuarioService service) {
        this.service = service;
    }

    @PostMapping
    public ProntuarioResponseDTO salvar(@RequestBody ProntuarioRequestDTO dto) {

        return service.salvar(dto);
    }

    @GetMapping("/{id}")
    public ProntuarioResponseDTO buscarPorId(@PathVariable Long id) {

        return service.buscarPorId(id);
    }
}