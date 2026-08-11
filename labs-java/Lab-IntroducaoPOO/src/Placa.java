class Placa {
    String placa;
    int tipo;

    Placa() {
    }

    Placa(String placa, int tipo) {
        this.placa = placa;
        this.tipo = tipo;
    }

    String getTipoString() {
        String tipoVeiculo = switch (this.tipo) {
            case 1 -> "Normal";
            case 2 -> "Servico";
            case 3 -> "Oficial";
            case 4 -> "Auto Escola";
            case 5 -> "Prototipo";
            case 6 -> "Colecionador";
            default -> "Outros";
        };
        return tipoVeiculo;
    }

    String getDescricao() {
        return "Placa:" + " placa=" + this.placa + ", tipo=" + this.getTipoString() + ", estacionamentoLivre="
                + this.temEstacionamentoLivre() + ".";
    }

    boolean temEstacionamentoLivre() {
        boolean resultado = switch (this.tipo) {
            case 2 -> true;
            case 3 -> true;
            default -> false;
        };
        return resultado;
    }
}
