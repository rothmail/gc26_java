/** Entidade: guarda o estado da picareta e as regras do próprio estado (SRP). Sem prints. */
public class Picareta {
    private final Material material;
    private final int forca;
    private int durabilidade;

    public Picareta(Material material, int durabilidade, int forca) {
        if (durabilidade <= 0 || forca <= 0) {
            throw new IllegalArgumentException("Picareta inválida!");
        }
        this.material = material;
        this.durabilidade = durabilidade;
        this.forca = forca;
    }

    public Material getMaterial() { return material; }
    public int getForca() { return forca; }
    public int getDurabilidade() { return durabilidade; }
    public boolean estaQuebrada() { return durabilidade <= 0; }

    /** Gasta 1 de durabilidade por bloco; devolve quantos blocos foram realmente minerados. */
    public int minerar(int blocos) {
        int minerados = Math.min(blocos, Math.max(durabilidade, 0));
        durabilidade -= minerados;
        return minerados;
    }

    /** Repara respeitando o limite do material; devolve a durabilidade nova. */
    public int reparar(int quantidade) {
        durabilidade = Math.min(durabilidade + quantidade, material.getDurabilidadeMaxima());
        return durabilidade;
    }

    public String descricao() {
        return "Picareta de " + material.name().toLowerCase()
                + " (D: " + durabilidade + ", F: " + forca + ")";
    }
}
