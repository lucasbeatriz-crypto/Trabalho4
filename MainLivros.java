import java.util.Locale;

public class MainLivros {
    public static void main(String[] args) {
        // Garante a formatação monetária com vírgula (padrão brasileiro)
        Locale localeBR = new Locale("pt", "BR");

        Livro[] livros = new Livro[5];
        livros[0] = new Livro("Java: Como Programar", 289.00);
        livros[1] = new Livro("O Cortiço", 29.90);
        livros[2] = new Livro("Clean Code", 85.00);
        livros[3] = new Livro("Dom Casmurro", 38.30);
        livros[4] = new Livro("A Hora da Estrela", 45.00);

        // Exercício 3 — Total e preço médio
        double total = 0.0;
        for (Livro livro : livros) {
            total += livro.getPreco();
        }
        double media = total / livros.length;

        System.out.println("--- Exercício 3 ---");
        System.out.printf(localeBR, "Total: R$ %.2f%n", total);
        System.out.printf(localeBR, "Preço médio: R$ %.2f%n", media);

        // Exercício 4 — Livro mais caro e mais barato
        Livro maisCaro = livros[0];
        Livro maisBarato = livros[0];

        for (int i = 1; i < livros.length; i++) {
            if (livros[i].getPreco() > maisCaro.getPreco()) {
                maisCaro = livros[i];
            }
            if (livros[i].getPreco() < maisBarato.getPreco()) {
                maisBarato = livros[i];
            }
        }

        System.out.println("\n--- Exercício 4 ---");
        System.out.printf(localeBR, "Mais caro: %s (R$ %.2f)%n", maisCaro.getTitulo(), maisCaro.getPreco());
        System.out.printf(localeBR, "Mais barato: %s (R$ %.2f)%n", maisBarato.getTitulo(), maisBarato.getPreco());

        // Exercício 5 — Contar livros acima de R$ 50,00
        int contadorAcima50 = 0;
        for (Livro livro : livros) {
            if (livro.getPreco() > 50.00) {
                contadorAcima50++;
            }
        }

        System.out.println("\n--- Exercício 5 ---");
        System.out.println("Livros acima de R$ 50,00: " + contadorAcima50);
    }
}