package clinica;

public class Fisioterapeuta extends Medico {

    public Fisioterapeuta(String nome) {
        super(nome, "Fisioterapeuta");
    }

    public void aplicarExercicios(Paciente p) {
        System.out.println("Aplicando exercícios de reabilitação em " + p.getNome());
    }

    public void avaliarPostura(Paciente p) {
        System.out.println("Avaliando postura de " + p.getNome());
    }
}
