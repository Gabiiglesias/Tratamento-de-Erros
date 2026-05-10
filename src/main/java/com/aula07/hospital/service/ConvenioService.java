package com.aula07.hospital.service;

import com.aula07.hospital.dto.ConvenioRequestDTO;
import com.aula07.hospital.dto.ConvenioResponseDTO;
import com.aula07.hospital.exception.RegraNegocioException;
import com.aula07.hospital.model.Convenio;
import com.aula07.hospital.repository.ConvenioRepository;
import org.springframework.stereotype.Service;

@Service
public class ConvenioService {

    private final ConvenioRepository repository;

    public ConvenioService(ConvenioRepository repository) {
        this.repository = repository;
    }

    private Convenio toEntity(ConvenioRequestDTO dto) {
        Convenio convenio = new Convenio();
        convenio.setNome(dto.getNome());
        return convenio;
    }

    private ConvenioResponseDTO toDTO(Convenio convenio) {
        return ConvenioResponseDTO.builder()
                .nome(convenio.getNome())
                .build();
    }

    public ConvenioResponseDTO salvar(ConvenioRequestDTO dto) {

        Convenio convenio = toEntity(dto);

        Convenio salvo = repository.save(convenio);

        return toDTO(salvo);
    }

    public ConvenioResponseDTO buscarPorId(Long id) {

        Convenio convenio = repository.findById(id)
                .orElseThrow(() ->
                        new RegraNegocioException("Convênio não encontrado"));

        return toDTO(convenio);
    }
}