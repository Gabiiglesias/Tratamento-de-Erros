package com.aula07.hospital.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class ProntuarioRequestDTO {

    @NotBlank(message = "Descrição é obrigatória")
    private String descricao;
}