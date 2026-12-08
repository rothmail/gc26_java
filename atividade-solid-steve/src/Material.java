/** Materiais de picareta. Para criar um novo, basta adicionar uma constante (OCP). */
public enum Material {
    MADEIRA(50), PEDRA(70), FERRO(100), OURO(30);

    private final int durabilidadeMaxima;

    Material(int durabilidadeMaxima) {
        this.durabilidadeMaxima = durabilidadeMaxima;
    }

    public int getDurabilidadeMaxima() {
        return durabilidadeMaxima;
    }
}
