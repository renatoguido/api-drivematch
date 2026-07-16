package com.rtz.api_drivematch.mapper;

import com.rtz.api_drivematch.dto.aluno.AlunoRequestDTO;
import com.rtz.api_drivematch.dto.aluno.AlunoResponseDTO;
import com.rtz.api_drivematch.entity.Aluno;


public class MapperAluno {
    public static Aluno toEntity(AlunoRequestDTO dto) {

        Aluno aluno = new Aluno();

        aluno.setNome(dto.getNome());
        aluno.setEmail(dto.getEmail());
        aluno.setTelefone(dto.getTelefone());

        return aluno;
    }

    public static AlunoResponseDTO toResponse(Aluno aluno) {

        AlunoResponseDTO dto = new AlunoResponseDTO();

        dto.setId(aluno.getId());
        dto.setNome(aluno.getNome());
        dto.setEmail(aluno.getEmail());
        dto.setTelefone(aluno.getTelefone());

        return dto;
    }
}
