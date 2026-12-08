package com.cybertron.autobot;

/**
 * Representa um Autobot da base.
 *
 * <p>Os campos são privados de propósito: o Energon só pode mudar por
 * {@link #recarregar(double)}, que garante a regra de que um Autobot com
 * Energon negativo não pode ser reparado. Assim nenhuma outra classe
 * deixa o Autobot num estado inválido por acidente.</p>
 */
public class Autobot {

    private final String nome;
    private double energon;
    private final int nivel;

    /**
     * Cria um Autobot.
     *
     * @param nome    nome usado para buscar o Autobot na base
     * @param energon quantidade inicial de Energon (energia)
     * @param nivel   nível de experiência do Autobot
     */
    public Autobot(String nome, double energon, int nivel) {
        this.nome = nome;
        this.energon = energon;
        this.nivel = nivel;
    }

    public String getNome() {
        return nome;
    }

    public double getEnergon() {
        return energon;
    }

    public int getNivel() {
        return nivel;
    }

    /**
     * Soma Energon ao Autobot.
     *
     * <p>Existe como método (e não como campo público) para que a base tenha
     * um único ponto de alteração do Energon, onde regras futuras (limite
     * máximo, por exemplo) possam ser aplicadas.</p>
     *
     * @param quantidade Energon a adicionar
     */
    public void recarregar(double quantidade) {
        this.energon += quantidade;
    }
}
