/** Responsável só por orquestrar e relatar o reparo. */
public class ServicoDeReparo {
    private final Saida saida;

    public ServicoDeReparo(Saida saida) {
        this.saida = saida;
    }

    public int reparar(Picareta picareta, int quantidade) {
        saida.escrever("\n=== REPARANDO PICARETA DE " + picareta.getMaterial() + " ===");
        saida.escrever("Durabilidade atual: " + picareta.getDurabilidade());
        saida.escrever("Quantidade a reparar: " + quantidade);

        int nova = picareta.reparar(quantidade);
        saida.escrever(" Durabilidade nova: " + nova);
        return nova;
    }
}
