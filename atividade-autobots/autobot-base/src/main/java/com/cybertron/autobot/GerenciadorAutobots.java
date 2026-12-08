package com.cybertron.autobot;

import java.util.ArrayList;
import java.util.List;

/**
 * Gerencia os Autobots da base: cadastro, busca, reparo e classificação.
 */
public class GerenciadorAutobots {

    /** Energon acima do qual o Autobot é considerado ELITE. */
    private static final double LIMITE_ENERGON_ELITE = 500.0;

    /** Energon acima do qual o Autobot é considerado PADRAO (e abaixo do ELITE). */
    private static final double LIMITE_ENERGON_PADRAO = 200.0;

    /** Energon devolvido ao Autobot em cada reparo. */
    private static final double ENERGON_POR_REPARO = 100.0;

    private final List<Autobot> autobots = new ArrayList<>();

    /**
     * Cadastra um Autobot na base.
     *
     * @param autobot Autobot a cadastrar
     */
    public void adicionar(Autobot autobot) {
        autobots.add(autobot);
    }

    /**
     * Soma o Energon de todos os Autobots cadastrados.
     *
     * <p>Usa o for-each para não depender de índices: o laço anterior
     * ia até {@code size()} e estourava {@code IndexOutOfBoundsException}
     * na última volta.</p>
     *
     * @return Energon total da base; 0 se não houver Autobots
     */
    public double calcularEnergonTotal() {
        double total = 0;
        for (Autobot autobot : autobots) {
            total += autobot.getEnergon();
        }
        return total;
    }

    /**
     * Busca um Autobot pelo nome.
     *
     * <p>Compara com {@code equals}, que compara o conteúdo do texto.
     * O {@code ==} comparava a referência na memória e falhava para
     * textos iguais criados em lugares diferentes (ex.: {@code new String}).</p>
     *
     * @param nome nome procurado
     * @return o Autobot encontrado, ou {@code null} se não existir
     */
    public Autobot buscar(String nome) {
        for (Autobot autobot : autobots) {
            if (autobot.getNome().equals(nome)) {
                return autobot;
            }
        }
        return null;
    }

    /**
     * Repara um Autobot devolvendo {@value #ENERGON_POR_REPARO} de Energon.
     *
     * <p>Um Autobot com Energon negativo está com a leitura corrompida e
     * não pode ser reparado às cegas. Em vez de silenciar o problema, o
     * método lança exceção para que quem chamou saiba que o reparo
     * não aconteceu.</p>
     *
     * @param autobot Autobot a reparar
     * @throws IllegalStateException se o Energon do Autobot for negativo
     */
    public void reparar(Autobot autobot) {
        if (autobot.getEnergon() < 0) {
            throw new IllegalStateException(
                    "Energon negativo, reparo impossivel: " + autobot.getNome());
        }
        autobot.recarregar(ENERGON_POR_REPARO);
    }

    /**
     * Classifica o Autobot pelo Energon: acima de 500 é ELITE,
     * acima de 200 é PADRAO, o resto é RESERVA.
     *
     * @param autobot Autobot a classificar
     * @return "ELITE", "PADRAO" ou "RESERVA"
     */
    public String classificar(Autobot autobot) {
        double energon = autobot.getEnergon();
        if (energon > LIMITE_ENERGON_ELITE) {
            return "ELITE";
        } else if (energon > LIMITE_ENERGON_PADRAO) {
            return "PADRAO";
        } else {
            return "RESERVA";
        }
    }
}
