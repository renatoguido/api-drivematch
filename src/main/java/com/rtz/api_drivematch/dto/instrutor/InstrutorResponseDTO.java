package com.rtz.api_drivematch.dto.instrutor;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class InstrutorResponseDTO {
    private Long id;
    private String nome;
    private String email;
    private String telefone;
    private String categoria;
    private double valorHora;
    private String cidade;
    private double avaliacao;
}
