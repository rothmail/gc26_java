# A Base dos Autobots — relatório dos 7 erros

**Erro 1: laço vai um índice além do fim da lista (o único que impede de rodar)**
Onde: `GerenciadorAutobots.calcularEnergonTotal`
Boa prática violada: limites de laço / uso de for-each
Correção: `i <= lista.size()` lançava `IndexOutOfBoundsException` (Index 3, length 3). Troquei por for-each, que não depende de índice.

**Erro 2: strings comparadas com `==`**
Onde: `GerenciadorAutobots.buscar`
Boa prática violada: String sempre com `.equals()`
Correção: `==` compara referência, não conteúdo; `new String("Bumblebee")` não era encontrado. Agora usa `autobot.getNome().equals(nome)`.

**Erro 3: exceção engolida (catch vazio)**
Onde: `GerenciadorAutobots.reparar`
Boa prática violada: tratamento de exceções (catch nunca vazio)
Correção: o `catch (Exception)` vazio escondia o erro de "Energon negativo". Removi o try/catch e o método agora lança `IllegalStateException`, documentada com `@throws`.

**Erro 4: campos públicos**
Onde: `Autobot` (`n`, `e`, `nivel`)
Boa prática violada: encapsulamento (campos sempre private)
Correção: campos `private` (nome e nível `final`), acesso por `getNome()`, `getEnergon()`, `getNivel()` e alteração só por `recarregar(...)`.

**Erro 5: números mágicos**
Onde: `GerenciadorAutobots.classificar` (500, 200) e `reparar` (100)
Boa prática violada: constantes em vez de números mágicos
Correção: `LIMITE_ENERGON_ELITE`, `LIMITE_ENERGON_PADRAO` e `ENERGON_POR_REPARO`.

**Erro 6: nomes que não dizem nada**
Onde: `Autobot` (`n`, `e`), `GerenciadorAutobots` (`lista`, `a`, `ex`)
Boa prática violada: nomenclatura clara
Correção: `nome`, `energon`, `autobots`, `autobot`.

**Erro 7: documentação que repete o código ou não existe**
Onde: Javadoc de `Autobot` e `GerenciadorAutobots` ("Gerencia os Autobots da base.", métodos sem doc)
Boa prática violada: documentação (Javadoc) que explica o porquê
Correção: Javadoc em tudo que é público, explicando a regra e o motivo (por que o campo é privado, por que `equals`, por que lançar exceção, o que cada limite significa).

## Resultado
```
Energon total: 1350.0
Encontrado: Bumblebee
Energon do Ratchet: 280.0
Classificacao: PADRAO
```
(igual ao esperado no enunciado; também testado: `new String("Bumblebee")` é encontrado e Energon negativo lança exceção)

Falta só o **print** do programa rodando na sua máquina (IntelliJ ou `mvn compile` + `mvn exec:java -Dexec.mainClass="com.cybertron.autobot.Main"`).
