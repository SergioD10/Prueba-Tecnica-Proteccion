package com.example;

public class Adicional {
    public Double notamasalta(Double[] notas){
        Double notaMasAlta = notas[0];
        for (Double nota : notas) {
            if (nota > notaMasAlta) {
                notaMasAlta = nota;
            }
        }
        return notaMasAlta;
    }

    public Double notamenor(Double[] notas){
        Double notaMenor = notas[0];
        for (Double nota : notas) {
            if (nota < notaMenor) {
                notaMenor = nota;
            }
        }
        return notaMenor;
    }

    public String tendencia(Double[] notas){
        String tend;
        if (notas[0].equals(notas[1]) && notas[1].equals(notas[2])) {
            tend = "Todas las notas son iguales";
        } else if(notas[0]<=notas[1] && notas[1]<=notas[2]){
            tend = "La tendencia es ascendente";
        } else if(notas[0]>=notas[1] && notas[1]>=notas[2]){
            tend = "La tendencia es descendente";
        } else {
            tend = "La tendencia es inestable";
        }
        return tend;
    }
}