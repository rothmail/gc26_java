public class Main {
    public static void main(String[] args) {
        Saida saida = new SaidaConsole();
        FabricaDePicaretas fabrica = new FabricaDePicaretas(saida);
        ServicoDeMineracao mineracao = new ServicoDeMineracao(saida);
        ServicoDeReparo reparo = new ServicoDeReparo(saida);

        saida.escrever("VELHO STEVE - FÁBRICA DE PICARETAS (versão SOLID)");

        Picareta madeira = fabrica.fabricar(Material.MADEIRA, 50, 5);
        Picareta pedra = fabrica.fabricar(Material.PEDRA, 70, 8);
        Picareta ferro = fabrica.fabricar(Material.FERRO, 100, 12);

        saida.escrever("\nPicaretas fabricadas:");
        saida.escrever("  • " + madeira.descricao());
        saida.escrever("  • " + pedra.descricao());
        saida.escrever("  • " + ferro.descricao());

        saida.escrever("\n  Usando picaretas para minerar...");
        mineracao.minerar(ferro, 30);
        mineracao.minerar(ferro, 20);

        saida.escrever("\n Criando picareta de ouro...");
        Picareta ouro = fabrica.fabricar(Material.OURO, 30, 15);

        saida.escrever("\n Reparando a picareta de ferro...");
        reparo.reparar(ferro, 50);

        saida.escrever("\nEstado final das picaretas:");
        saida.escrever("  • " + madeira.descricao());
        saida.escrever("  • " + pedra.descricao());
        saida.escrever("  • " + ferro.descricao());
        saida.escrever("  • " + ouro.descricao());
    }
}
