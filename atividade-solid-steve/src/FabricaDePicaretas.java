/** Responsável só por fabricar picaretas e informar o resultado. */
public class FabricaDePicaretas {
    private final Saida saida;

    public FabricaDePicaretas(Saida saida) {
        this.saida = saida;
    }

    public Picareta fabricar(Material material, int durabilidade, int forca) {
        saida.escrever("\n=== FABRICANDO PICARETA ===");
        saida.escrever("Material: " + material);
        saida.escrever("Durabilidade: " + durabilidade);
        saida.escrever("Força: " + forca);
        try {
            Picareta picareta = new Picareta(material, durabilidade, forca);
            saida.escrever("Picareta de " + material.name().toLowerCase() + " fabricada com sucesso!");
            return picareta;
        } catch (IllegalArgumentException e) {
            saida.escrever(" " + e.getMessage());
            return null;
        }
    }
}
