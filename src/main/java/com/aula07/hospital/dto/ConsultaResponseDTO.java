package com.aula07.hospital.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ConsultaResponseDTO {

    private String descricao;
}