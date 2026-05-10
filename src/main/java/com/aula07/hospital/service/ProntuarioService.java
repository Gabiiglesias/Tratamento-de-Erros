package com.aula07.hospital.service;

import com.aula07.hospital.dto.ProntuarioRequestDTO;
import com.aula07.hospital.dto.ProntuarioResponseDTO;
import com.aula07.hospital.exception.RegraNegocioException;
import com.aula07.hospital.model.Prontuario;
import com.aula07.hospital.repository.ProntuarioRepository;
import org.springframework.stereotype.Service;

@Service
public class ProntuarioService {

    private final ProntuarioRepository repository;

    public ProntuarioService(ProntuarioRepository repository) {
        this.repository = repository;
    }

    private Prontuario toEntity(ProntuarioRequestDTO dto) {

        Prontuario prontuario = new Prontuario();

        prontuario.setDescricao(dto.getDescricao());

        return prontuario;
    }

    private ProntuarioResponseDTO toDTO(Prontuario prontuario) {

        return ProntuarioResponseDTO.builder()
                .descricao(prontuario.getDescricao())
                .build();
    }

    public ProntuarioResponseDTO salvar(ProntuarioRequestDTO dto) {

        Prontuario prontuario = toEntity(dto);

        Prontuario salvo = repository.save(prontuario);

        return toDTO(salvo);
    }

    public ProntuarioResponseDTO buscarPorId(Long id) {

        Prontuario prontuario = repository.findById(id)
                .orElseThrow(() ->
                        new RegraNegocioException("Prontuário não encontrado"));

        return toDTO(prontuario);
    }
}