package clinica;

public class Consulta {
    private Paciente paciente;
    private Medico medico;
    private String data;

    public Consulta(Paciente paciente, Medico medico, String data) {
        this.paciente = paciente;
        this.medico = medico;
        this.data = data;
    }

    public void marcarConsulta() {
        System.out.println("Consulta marcada com " + medico.nome + " para " + paciente.getNome() + " em " + data);
    }

    public void cancelarConsulta() {
        System.out.println("Consulta cancelada para " + paciente.getNome());
    }

    public void mostrarDetalhes() {
        System.out.println("Consulta: " + paciente.getNome() + " com " + medico.nome + " - " + data);
    }
}
