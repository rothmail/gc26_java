/** Responsável só por orquestrar e relatar a mineração. */
public class ServicoDeMineracao {
    private final Saida saida;

    public ServicoDeMineracao(Saida saida) {
        this.saida = saida;
    }

    public int minerar(Picareta picareta, int blocos) {
        saida.escrever("\n=== MINERANDO COM PICARETA DE " + picareta.getMaterial() + " ===");
        saida.escrever("Durabilidade atual: " + picareta.getDurabilidade());
        saida.escrever("Força: " + picareta.getForca());
        saida.escrever("Blocos a minerar: " + blocos);

        if (picareta.estaQuebrada()) {
            saida.escrever("Picareta quebrada!");
            return 0;
        }

        int minerados = picareta.minerar(blocos);
        if (minerados < blocos) {
            saida.escrever(" Picareta quebrou no bloco " + (minerados + 1));
        }
        saida.escrever("\nMinerados " + minerados + " blocos");
        saida.escrever("Durabilidade restante: " + picareta.getDurabilidade());
        if (picareta.estaQuebrada()) {
            saida.escrever(" A picareta de " + picareta.getMaterial().name().toLowerCase()
                    + " quebrou completamente!");
        }
        return picareta.getDurabilidade();
    }
}
