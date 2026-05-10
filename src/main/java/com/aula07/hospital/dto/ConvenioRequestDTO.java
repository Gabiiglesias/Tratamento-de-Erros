package com.aula07.hospital.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class ConvenioRequestDTO {

    @NotBlank(message = "Nome é obrigatório")
    private String nome;
}