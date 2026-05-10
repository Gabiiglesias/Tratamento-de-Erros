package com.aula07.hospital.controller;

import com.aula07.hospital.dto.MedicoRequestDTO;
import com.aula07.hospital.dto.MedicoResponseDTO;
import com.aula07.hospital.service.MedicoService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/medico")
public class MedicoController {

    private final MedicoService service;

    public MedicoController(MedicoService service) {
        this.service = service;
    }

    @PostMapping
    public MedicoResponseDTO salvar(@RequestBody MedicoRequestDTO dto) {
        return service.salvar(dto);
    }

    @GetMapping("/{id}")
    public MedicoResponseDTO buscarPorId(@PathVariable Long id) {

        return service.buscarPorId(id);
    }
}