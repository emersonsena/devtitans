package br.edu.ufam.icomp.lab_encapsulamento;

import java.util.Random;

public class Celular implements Localizavel {
    private int codPais;
    private int codArea;
    private int numero;

    public Celular(int codPais, int codArea, int numero) {
        this.codPais = codPais;
        this.codArea = codArea;
        this.numero = numero;
    }

    public int getCodPais() {
        return codPais;
    }

    public int getCodArea() {
        return codArea;
    }

    public int getNumero() {
        return numero;
    }

    public final void setCodPais(int codPais) {
        this.codPais = codPais;
    }

    public final void setCodArea(int codArea) {
        this.codArea = codArea;
    }

    public final void setNumero(int numero) {
        this.numero = numero;
    }

    @Override
    public Posicao getPosicao() {

        final double LAT_VALOR_MINO = -3.160000;
        final double LAT_VALOR_MAXIMO = -2.960000;
        final double LONG_VALOR_MINIMO = -60.120000;
        final double LONG_VALOR_MAXIMO = -59.820000;
        final double ALT_MINIMO = 15.0;
        final double ALT_MAXIMO = 100.0;

        Random r = new Random();
        double latitude = LAT_VALOR_MINO + (LAT_VALOR_MAXIMO - LAT_VALOR_MINO) * r.nextDouble();
        double longitude = LONG_VALOR_MINIMO + (LONG_VALOR_MAXIMO - LONG_VALOR_MINIMO) * r.nextDouble();
        double altitude = ALT_MINIMO + (ALT_MAXIMO - ALT_MINIMO) * r.nextDouble();
        Posicao posicao = new Posicao(latitude, longitude, altitude);
        // Implementação necessária
        return posicao;
    }

    @Override
    public double getErroLocalizacao() {
        // Implementação necessária
        return 50.0;
    }
}
