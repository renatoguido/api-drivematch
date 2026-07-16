package com.rtz.api_drivematch.mapper;

import com.rtz.api_drivematch.dto.aluno.AlunoRequestDTO;
import com.rtz.api_drivematch.dto.aluno.AlunoResponseDTO;
import com.rtz.api_drivematch.dto.instrutor.InstrutorRequestDTO;
import com.rtz.api_drivematch.dto.instrutor.InstrutorResponseDTO;
import com.rtz.api_drivematch.entity.Aluno;
import com.rtz.api_drivematch.entity.Instrutor;

public class MapperInstrutor {
    public static Instrutor toEntity(InstrutorRequestDTO dto) {

        Instrutor instrutor = new Instrutor();

        instrutor.setNome(dto.getNome());
        instrutor.setEmail(dto.getEmail());
        instrutor.setTelefone(dto.getTelefone());
        instrutor.setCategoria(dto.getCategoria());
        instrutor.setValorHora(dto.getValorHora());
        instrutor.setCidade(dto.getCidade());
        instrutor.setAvaliacao(dto.getAvaliacao());

        return instrutor;
    }

    public static InstrutorResponseDTO toResponse(Instrutor instrutor) {

        InstrutorResponseDTO dto = new InstrutorResponseDTO();

        dto.setId(instrutor.getId());
        dto.setNome(instrutor.getNome());
        dto.setEmail(instrutor.getEmail());
        dto.setTelefone(instrutor.getTelefone());
        dto.setCategoria(instrutor.getCategoria());
        dto.setValorHora(instrutor.getValorHora());
        dto.setCidade(instrutor.getCidade());
        dto.setAvaliacao(instrutor.getAvaliacao());

        return dto;
    }
}
