public class Main {
    public static void main(String[] args) {
        Aluno[] alunos = {
            new Aluno(1, "Ana", 8, 9, 7),
            new Aluno(2, "Bruno", 5, 6, 5),
            new Aluno(3, "Carla", 1, 2, 3)
        };
        for (Aluno a : alunos) {
            System.out.printf("%s: média %.2f, precisa na final: %.2f%n", a.getNome(), a.media(), a.notaNecessariaNaFinal());
        }
    }
}
