public void idadeInvalida(int idade) throws IdadeInvalidaException {
    if (idade < 0 || idade > 120) {
        throw new IdadeInvalidaException("Idade inválida: " + idade);
    }
    this.idade = idade;
}