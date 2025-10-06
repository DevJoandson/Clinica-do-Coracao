package clinica;

public class Medico {
    protected String nome;
    protected String especialidade;

    public Medico(String nome, String especialidade) {
        this.nome = nome;
        this.especialidade = especialidade;
    }

    public void atenderPaciente(Paciente p) {
        System.out.println("Dr(a). " + nome + " está atendendo o paciente " + p.getNome());
    }

    public void emitirReceita() {
        System.out.println("Receita emitida por " + nome);
    }

    public void mostrarEspecialidade() {
        System.out.println("Especialidade: " + especialidade);
    }
}
