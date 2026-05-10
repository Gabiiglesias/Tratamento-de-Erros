package com.aula07.hospital.service;

import com.aula07.hospital.dto.ReceitaRequestDTO;
import com.aula07.hospital.dto.ReceitaResponseDTO;
import com.aula07.hospital.exception.RegraNegocioException;
import com.aula07.hospital.model.Receita;
import com.aula07.hospital.repository.ReceitaRepository;
import org.springframework.stereotype.Service;

@Service
public class ReceitaService {

    private final ReceitaRepository repository;

    public ReceitaService(ReceitaRepository repository) {
        this.repository = repository;
    }

    private Receita toEntity(ReceitaRequestDTO dto) {

        Receita receita = new Receita();

        receita.setDescricao(dto.getDescricao());

        return receita;
    }

    private ReceitaResponseDTO toDTO(Receita receita) {

        return ReceitaResponseDTO.builder()
                .descricao(receita.getDescricao())
                .build();
    }

    public ReceitaResponseDTO salvar(ReceitaRequestDTO dto) {

        Receita receita = toEntity(dto);

        Receita salva = repository.save(receita);

        return toDTO(salva);
    }

    public ReceitaResponseDTO buscarPorId(Long id) {

        Receita receita = repository.findById(id)
                .orElseThrow(() ->
                        new RegraNegocioException("Receita não encontrada"));

        return toDTO(receita);
    }
}