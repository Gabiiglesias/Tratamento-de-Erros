package com.aula07.hospital.service;

import com.aula07.hospital.dto.MedicoRequestDTO;
import com.aula07.hospital.dto.MedicoResponseDTO;
import com.aula07.hospital.exception.RegraNegocioException;
import com.aula07.hospital.model.Medico;
import com.aula07.hospital.repository.MedicoRepository;
import org.springframework.stereotype.Service;

@Service
public class MedicoService {

    private final MedicoRepository repository;

    public MedicoService(MedicoRepository repository) {
        this.repository = repository;
    }

    public MedicoResponseDTO salvar(MedicoRequestDTO dto) {

        Medico medico = new Medico();

        medico.setNome(dto.getNome());
        medico.setEspecialidade(dto.getEspecialidade());

        Medico salvo = repository.save(medico);

        return MedicoResponseDTO.builder()
                .nome(salvo.getNome())
                .especialidade(salvo.getEspecialidade())
                .build();
    }

    public MedicoResponseDTO buscarPorId(Long id) {

        Medico medico = repository.findById(id)
                .orElseThrow(() ->
                        new RegraNegocioException("Médico não encontrado"));

        return MedicoResponseDTO.builder()
                .nome(medico.getNome())
                .especialidade(medico.getEspecialidade())
                .build();
    }
}