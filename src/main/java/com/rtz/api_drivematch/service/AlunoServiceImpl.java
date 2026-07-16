package com.rtz.api_drivematch.service;

import com.rtz.api_drivematch.dto.aluno.AlunoRequestDTO;
import com.rtz.api_drivematch.dto.aluno.AlunoResponseDTO;
import com.rtz.api_drivematch.entity.Aluno;
import com.rtz.api_drivematch.mapper.MapperAluno;
import com.rtz.api_drivematch.repository.AlunoRepository;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;
import java.util.Optional;

public class AlunoServiceImpl implements AlunoService {

    @Autowired
    private AlunoRepository alunoRepository;

    @Override
    public AlunoResponseDTO cadastrar(AlunoRequestDTO dto) {
        Aluno aluno = MapperAluno.toEntity(dto);

        aluno = alunoRepository.save(aluno);

        return MapperAluno.toResponse(aluno);
    }

    @Override
    public List<AlunoResponseDTO> listar() {
        List<Aluno> alunos = (List<Aluno>) alunoRepository.findAll();

        return alunos.stream()
                .map(MapperAluno::toResponse)
                .toList();
    }

    @Override
    public AlunoResponseDTO buscarPorId(Long id) {
        Optional<Aluno> aluno = alunoRepository.findById(id);

        if (aluno.isEmpty()) {
            throw new RuntimeException("Aluno não encontrado.");
        }

        return MapperAluno.toResponse(aluno.get());
    }

    @Override
    public AlunoResponseDTO atualizar(Long id, AlunoRequestDTO dto) {
        Aluno aluno = alunoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Aluno não encontrado."));

        aluno.setNome(dto.getNome());
        aluno.setEmail(dto.getEmail());
        aluno.setTelefone(dto.getTelefone());

        aluno = alunoRepository.save(aluno);

        return MapperAluno.toResponse(aluno);
    }

    @Override
    public void deletar(Long id) {
        if (!alunoRepository.existsById(id)) {
            throw new RuntimeException("Aluno não encontrado.");
        }

        alunoRepository.deleteById(id);
    }
}
