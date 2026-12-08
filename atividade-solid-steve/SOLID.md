# Refatoração SOLID — proceduralOldSteveCode

| Princípio | Onde |
|---|---|
| **S** (responsabilidade única) | `Picareta` guarda estado e regras; `FabricaDePicaretas`, `ServicoDeMineracao` e `ServicoDeReparo` cuidam de cada fluxo; nada mistura regra com `println`. |
| **O** (aberto/fechado) | Novo material = nova constante em `Material`. O `switch` de limites foi eliminado. |
| **L** (Liskov) | `SaidaConsole` pode ser trocada por qualquer outra `Saida` sem quebrar os serviços. |
| **I** (segregação de interfaces) | `Saida` tem um único método; ninguém depende do que não usa. |
| **D** (inversão de dependência) | Serviços dependem da interface `Saida`, injetada no construtor, não de `System.out`. |

Outras melhorias: variáveis soltas (`p1Mat`, `p1Dur`...) viraram objetos `Picareta`; strings de material viraram enum; picareta inválida lança `IllegalArgumentException` em vez de devolver `null`.
Comportamento: a saída final é a mesma do código original (conferido rodando os dois).
Obs.: material desconhecido tinha limite 60 no original; com enum ele deixa de existir (basta adicionar a constante).
