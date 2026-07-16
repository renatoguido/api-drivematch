package com.rtz.api_drivematch.service;

import com.rtz.api_drivematch.dto.aluno.AlunoRequestDTO;
import com.rtz.api_drivematch.dto.aluno.AlunoResponseDTO;
import com.rtz.api_drivematch.entity.Aluno;
import com.rtz.api_drivematch.mapper.MapperAluno;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface AlunoService {

    AlunoResponseDTO cadastrar(AlunoRequestDTO dto);

    List<AlunoResponseDTO> listar();

    AlunoResponseDTO buscarPorId(Long id);

    AlunoResponseDTO atualizar(Long id, AlunoRequestDTO dto);

    void deletar(Long id);
}
