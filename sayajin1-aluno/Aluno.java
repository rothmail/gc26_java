/** Aluno matriculado em uma disciplina. */
public class Aluno {
    private static final double PESO_PROVA = 2.5;
    private static final double PESO_TRABALHO = 2.0;
    private static final double SOMA_PESOS = 2 * PESO_PROVA + PESO_TRABALHO; // 7
    private static final double MEDIA_APROVACAO = 7.0;
    private static final double MEDIA_MINIMA_FINAL = 3.0;
    private static final double MEDIA_FINAL_NECESSARIA = 5.0;

    private final int matricula;
    private final String nome;
    private final double prova1;
    private final double prova2;
    private final double trabalho;

    public Aluno(int matricula, String nome, double prova1, double prova2, double trabalho) {
        this.matricula = matricula;
        this.nome = nome;
        this.prova1 = prova1;
        this.prova2 = prova2;
        this.trabalho = trabalho;
    }

    public int getMatricula() { return matricula; }
    public String getNome() { return nome; }

    /** Média ponderada: cada prova pesa 2,5 e o trabalho pesa 2. */
    public double media() {
        return (prova1 * PESO_PROVA + prova2 * PESO_PROVA + trabalho * PESO_TRABALHO) / SOMA_PESOS;
    }

    /**
     * Nota necessária na prova final, ou 0 se o aluno não vai para a final.
     * Premissa (ajuste as constantes se o seu professor usar outra regra):
     * média >= 7 aprova direto; média < 3 reprova direto; entre 3 e 7 faz a final,
     * e (média + final) / 2 precisa ser >= 5, ou seja final = 10 - média.
     */
    public double notaNecessariaNaFinal() {
        double m = media();
        if (m >= MEDIA_APROVACAO || m < MEDIA_MINIMA_FINAL) {
            return 0;
        }
        return 2 * MEDIA_FINAL_NECESSARIA - m;
    }
}
