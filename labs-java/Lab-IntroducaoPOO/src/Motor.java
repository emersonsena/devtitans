class Motor {
    int tipo;
    double capacidade;
    int potencia;

    Motor() {
    }

    Motor(int tipo, double capacidade, int potencia) {
        this.tipo = tipo;
        this.capacidade = capacidade;
        this.potencia = potencia;
    }

    String getTipoString() {
        String tipoMotor = switch (this.tipo) {
            case 1 -> "Gasolina";
            case 2 -> "Alcool";
            case 3 -> "Flex";
            case 4 -> "Diesel";
            case 5 -> "Eletrico";
            default -> "Outros";
        };
        return tipoMotor;
    }

    String getDescricao() {
        return "Motor:" + " tipo=" + this.getTipoString() + ", capacidade=" + this.capacidade + "L" + ", potencia="
                + this.potencia + "CV" + ".";
    }

}
