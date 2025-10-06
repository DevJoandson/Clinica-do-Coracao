package clinica;

public class Principal {
    public static void main(String[] args) {
        Paciente p1 = new Paciente("João Silva", 45, "123.456.789-00");
        Medico m1 = new Medico("Dr. Carlos", "Cardiologista");
        Nutricionista n1 = new Nutricionista("Dra. Ana");
        Fisioterapeuta f1 = new Fisioterapeuta("Dr. Pedro");

        p1.mostrarDados();
        m1.atenderPaciente(p1);
        n1.montarDieta(p1);
        f1.aplicarExercicios(p1);

        Consulta c1 = new Consulta(p1, m1, "10/10/2025");
        c1.marcarConsulta();
        c1.mostrarDetalhes();
    }
}
