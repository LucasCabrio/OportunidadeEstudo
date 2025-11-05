package org.example.models;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class CalculoRequest {

    @NotNull @Min(0)
    private Double rendaMensal;

    @NotNull
    private Double nota;

    @NotBlank
    private String curso;

    public Double getRendaMensal() { return rendaMensal; }
    public void setRendaMensal(Double rendaMensal) { this.rendaMensal = rendaMensal; }
    public Double getNota() { return nota; }
    public void setNota(Double nota) { this.nota = nota; }
    public String getCurso() { return curso; }
    public void setCurso(String curso) { this.curso = curso; }
}