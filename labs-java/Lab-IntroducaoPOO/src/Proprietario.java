class Proprietario {
    String nome;
    int cnh;
    int anoNascimento;

    Proprietario() {
    }

    Proprietario(String nome, int cnh, int anoNascimento) {
        this.nome = nome;
        this.cnh = cnh;
        this.anoNascimento = anoNascimento;
    }

    int getIdade(int anoReferencia) {
        var idade = anoReferencia - this.anoNascimento;
        if (idade < 0) {
            throw new IllegalArgumentException("Ano de referência não pode ser menor que o ano de nascimento.");
        }
        return idade;
    }

    String getDescricao() {
        return "Proprietario:" + " nome=" + this.nome + ", cnh=" + this.cnh + ", anoNascimento="
                + this.anoNascimento + ".";
    }

}
