package clinica;

public class Paciente {
    private String nome;
    private int idade;
    private String cpf;

    public Paciente(String nome, int idade, String cpf) {
        this.nome = nome;
        this.idade = idade;
        this.cpf = cpf;
    }

    public void mostrarDados() {
        System.out.println("Paciente: " + nome + " | Idade: " + idade + " | CPF: " + cpf);
    }

    public void atualizarIdade(int novaIdade) {
        this.idade = novaIdade;
    }

    public String getNome() {
        return nome;
    }
}
