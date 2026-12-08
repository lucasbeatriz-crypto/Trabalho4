class BuscarAluno {
    String nome;
    double media;

    public Aluno(String nome, double media) {
        this.nome = nome;
        this.media = media;
    }
}

public class Exercicio6 {
    public static int buscarPorNome(Aluno[] alunos, String nome) {
        for (int i = 0; i < alunos.length; i++) {
            if (alunos[i] != null && alunos[i].nome.equals(nome)) {
                return i;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        // Vetor de exemplo baseado na saída esperada
        Aluno[] alunos = {
            new Aluno("Carlos", 8.0),
            new Aluno("Severino", 7.25),
            new Aluno("Mariana", 9.1)
        };

        String[] buscas = {"Severino", "Fernanda"};

        for (String nomeBusca : buscas) {
            int pos = buscarPorNome(alunos, nomeBusca);
            if (pos != -1) {
                System.out.println(alunos[pos].nome + " | média: " + alunos[pos].media);
            } else {
                System.out.println(nomeBusca + ": aluno não encontrado.");
            }
        }
    }
}