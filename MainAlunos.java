import java.util.Locale;

public class MainAlunos {
    public static void main(String[] args) {
        // Garante o uso de ponto decimal na saída (ex: 8.5)
        Locale.setDefault(Locale.US);

        Aluno[] alunos = new Aluno[4];
        alunos[0] = new Aluno("Luiz", 8.5);
        alunos[1] = new Aluno("Patrícia", 5.5);
        alunos[2] = new Aluno("Severino", 7.25);
        alunos[3] = new Aluno("Jackson", 9.0);

    
        System.out.println("--- Exercício 1 ---");
        for (int i = 0; i < alunos.length; i++) {
            System.out.println(alunos[i].getNome() + " | média: " + alunos[i].getMedia());
        }
        System.out.println("\n--- Exercício 2 ---");
        System.out.println("Aprovados:");
        for (Aluno aluno : alunos) {
            if (aluno.getMedia() >= 7.0) {
                System.out.println(aluno.getNome());
            }
        }
    }
}
