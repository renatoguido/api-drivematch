package com.rtz.api_drivematch.dto.aluno;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AlunoRequestDTO {
    private String nome;
    private String email;
    private String telefone;
}
