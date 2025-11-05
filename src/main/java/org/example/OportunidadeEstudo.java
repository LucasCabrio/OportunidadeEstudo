package org.example;

public class OportunidadeEstudo {
    public double calcularBolsa(double rendaMensal, double nota, String curso){
        double bolsa = 0.0;

        // nota
        if (nota >= 9.0)       bolsa = 70.0;
        else if (nota >= 8.0)  bolsa = 50.0;
        else if (nota >= 7.0)  bolsa = 30.0;

        // renda
        if (rendaMensal < 2000.0)       bolsa += 20.0;
        else if (rendaMensal < 4000.0)  bolsa += 10.0;

        // curso (normaliza e usa break para não "cair")
        if (curso != null) {
            String c = curso.trim().toLowerCase();
            switch (c) {
                case "pos":
                case "pós":
                case "pós-graduação":
                case "pos-graduacao":
                    bolsa -= 10.0;
                    break; // ← impede cair no próximo case
                case "tecnico":
                case "técnico":
                case "curso tecnico":
                case "curso técnico":
                    bolsa += 5.0;
                    break;
                default:
                    // graduacao/otros: sem ajuste
            }
        }

        // limites
        if (bolsa < 0.0) bolsa = 0.0;
        else if (bolsa > 100.0) bolsa = 100.0;

        return bolsa;
    }
}