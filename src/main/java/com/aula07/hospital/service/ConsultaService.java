package com.aula07.hospital.service;

import com.aula07.hospital.dto.ConsultaRequestDTO;
import com.aula07.hospital.dto.ConsultaResponseDTO;
import com.aula07.hospital.exception.RegraNegocioException;
import com.aula07.hospital.model.Consulta;
import com.aula07.hospital.repository.ConsultaRepository;
import org.springframework.stereotype.Service;

@Service
public class ConsultaService {

    private final ConsultaRepository repository;

    public ConsultaService(ConsultaRepository repository) {
        this.repository = repository;
    }

    private Consulta toEntity(ConsultaRequestDTO dto) {
        Consulta consulta = new Consulta();
        consulta.setDescricao(dto.getDescricao());
        return consulta;
    }

    private ConsultaResponseDTO toDTO(Consulta consulta) {
        return ConsultaResponseDTO.builder()
                .descricao(consulta.getDescricao())
                .build();
    }

    public ConsultaResponseDTO salvar(ConsultaRequestDTO dto) {

        Consulta consulta = toEntity(dto);

        Consulta salva = repository.save(consulta);

        return toDTO(salva);
    }

    public ConsultaResponseDTO buscarPorId(Long id) {

        Consulta consulta = repository.findById(id)
                .orElseThrow(() ->
                        new RegraNegocioException("Consulta não encontrada"));

        return toDTO(consulta);
    }
}