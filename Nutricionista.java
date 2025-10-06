package clinica;

public class Nutricionista extends Medico {

    public Nutricionista(String nome) {
        super(nome, "Nutricionista");
    }

    public void montarDieta(Paciente p) {
        System.out.println("Dieta saudável criada para " + p.getNome());
    }

    public void acompanharProgresso(Paciente p) {
        System.out.println("Acompanhando progresso nutricional de " + p.getNome());
    }
}
