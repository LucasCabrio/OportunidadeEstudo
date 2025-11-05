package org.example.models;

public class CalculoResponse {
    private double bolsaPercentual;

    public CalculoResponse(double bolsaPercentual) {
        this.bolsaPercentual = bolsaPercentual;
    }

    public double getBolsaPercentual() { return bolsaPercentual; }
    public void setBolsaPercentual(double v) { this.bolsaPercentual = v; }
}