/** Abstração de saída de mensagens: as regras não dependem do System.out (DIP). */
public interface Saida {
    void escrever(String mensagem);
}
