
# Fase 2 — Testes de Caixa-Branca

## 1. Objetivo

Analisar estruturalmente o código-fonte da classe RegrasBiblioteca,
identificar os ramos não exercitados pela suíte da fase 1 e completar
a cobertura de testes.

O código-fonte disponibilizado pelo professor foi preservado.
Os resultados esperados continuam fundamentados na especificação
do Anexo A.

## 2. Ambiente e ferramentas

- Java 17.
- Maven.
- JUnit 5.
- JaCoCo 0.8.12.
- Git e GitHub.

## 3. Cobertura inicial

Após a integração do código-fonte, a suíte da fase 1 foi executada
com o comando:

    mvn clean test

Resultados:

- Testes executados: 74.
- Testes aprovados: 48.
- Testes reprovados: 26.
- Erros de execução: 0.
- Testes ignorados: 0.

Cobertura inicial da classe RegrasBiblioteca:

| Indicador | Cobertura |
|---|---:|
| Instruções | 100% |
| Ramos | 97% |
| Ramos exercitados | 39 de 40 |

A cobertura exata de ramos era de 97,5%, apresentada
pelo relatório JaCoCo como 97%.

O único método com cobertura parcial de ramos era podeEmprestar,
com 87% (7 de 8 ramos).

## 4. Complementação da suíte

### CB-01 — Empréstimo com multa no limite e atraso

Método analisado: podeEmprestar.

A implementação contém a seguinte expressão:

    return emprestimosAtivos <= limiteEmprestimos(tipo)
            && (multaPendenteCentavos < TOLERANCIA_MULTA_CENTAVOS
            || !possuiAtraso);

Devido à avaliação de curto-circuito, o ramo falso de
!possuiAtraso não era exercitado pela suíte inicial.

Foi acrescentado o seguinte teste à classe PodeEmprestarTest:

```java
@Test
void deveImpedirEmprestimoComMultaElevadaEAtraso() {
    assertFalse(regras.podeEmprestar(
            TipoUsuario.ALUNO, 0, 1000, true));
}
```

| Parâmetro | Valor |
|---|---|
| Tipo | ALUNO |
| Empréstimos ativos | 0 |
| Multa pendente | 1000 centavos |
| Possui atraso | true |
| Resultado esperado | false |
| Resultado obtido | false |
| Status | Aprovado |

O valor de 1000 centavos torna falsa a comparação
multaPendenteCentavos < TOLERANCIA_MULTA_CENTAVOS,
obrigando a avaliação de !possuiAtraso.

Como possuiAtraso é true, sua negação é false,
exercitando o ramo anteriormente não coberto.

O resultado esperado permanece coerente com a especificação,
pois a existência de atraso impede um novo empréstimo.

## 5. Convenções para os grafos

Conforme o enunciado, cada if, for, while, case e operador
ternário é considerado um nó predicado.

Operadores && e || não são contabilizados separadamente.
Chamadas a outros métodos não são expandidas nos grafos.

Os grafos são intraprocedimentais, com entrada e saída únicas.

As três fórmulas utilizadas são:

1. V(G) = E - N + 2
2. V(G) = P + 1
3. V(G) = R

Onde:

- E: quantidade de arestas.
- N: quantidade de nós.
- P: quantidade de nós predicados binários.
- R: quantidade de regiões, incluindo a região externa.

## 6. Método multaCentavos

### 6.1. Grafo de fluxo de controle

```mermaid
flowchart TD
    N1(["1 - Entrada"])
    N2["2 - exigirTipo; dias = diasAtraso"]
    N3{"3 - Tipo PROFESSOR?"}
    N4["4 - dias = Math.max(0, diasAtraso - 2)"]
    N5{"5 - dias <= 11?"}
    N6["6 - multa = dias * 100"]
    N7["7 - multa = 1000 + (dias - 10) * 200"]
    N8["8 - return multa"]
    N9(["9 - Saída"])

    N1 --> N2
    N2 --> N3
    N3 -->|V| N4
    N3 -->|F| N5
    N4 --> N5
    N5 -->|V| N6
    N5 -->|F| N7
    N6 --> N8
    N7 --> N8
    N8 --> N9
```

### 6.2. Complexidade ciclomática

- Nós: 9.
- Arestas: 10.
- Nós predicados: 2.
- Regiões internas: 2.
- Região externa: 1.

Pelas três fórmulas:

    V(G) = E - N + 2
    V(G) = 10 - 9 + 2 = 3

    V(G) = P + 1
    V(G) = 2 + 1 = 3

    V(G) = R
    V(G) = 2 + 1 = 3

Complexidade ciclomática: 3.

### 6.3. Conjunto-base de caminhos

| Caminho | Sequência de nós | Entrada | Esperado | Obtido | Status |
|---|---|---|---:|---:|---|
| MC1 | 1-2-3-5-6-8-9 | ALUNO, 1 | 100 | 100 | Aprovado |
| MC2 | 1-2-3-5-7-8-9 | ALUNO, 30 | 5000 | 5000 | Aprovado |
| MC3 | 1-2-3-4-5-6-8-9 | PROFESSOR, 3 | 0 | 100 | Reprovado |

### 6.4. Testes associados

Classe: MultaCentavosTest.

| Caminho | Teste |
|---|---|
| MC1 | deveCobrar100CentavosNoPrimeiroDia |
| MC2 | deveAtingirTetoDe5000CentavosNoDia30 |
| MC3 | professorNaoDevePagarNosTresPrimeirosDias |

MC1 estabelece o caminho de referência.

MC2 introduz o ramo falso da decisão do nó 5.

MC3 introduz o ramo verdadeiro da decisão do nó 3.

Os três caminhos são linearmente independentes e cobrem
todas as arestas do grafo.

O caminho MC3 reproduz o defeito DEF-005, encontrado
na fase 1.

Cobertura de ramos: 100% antes e depois.

## 7. Método podeRenovar

### 7.1. Grafo de fluxo de controle

```mermaid
flowchart TD
    N1(["1 - Entrada"])
    N2["2 - exigirTipo(tipo)"]
    N3{"3 - renovacoesFeitas < 0?"}
    N4["4 - Lançar IllegalArgumentException"]
    N5{"5 - Tipo PROFESSOR?"}
    N6["6 - maximo = 4"]
    N7["7 - maximo = 2"]
    N8["8 - return expressão booleana"]
    N9(["9 - Saída"])

    N1 --> N2
    N2 --> N3
    N3 -->|V| N4
    N3 -->|F| N5
    N4 --> N9
    N5 -->|V| N6
    N5 -->|F| N7
    N6 --> N8
    N7 --> N8
    N8 --> N9
```

O nó 8 representa a expressão:

    return renovacoesFeitas < maximo
            && !possuiReserva && !emAtraso;

Conforme a convenção do enunciado, os operadores
lógicos não são contabilizados como predicados adicionais.

### 7.2. Complexidade ciclomática

- Nós: 9.
- Arestas: 10.
- Nós predicados: 2.
- Regiões internas: 2.
- Região externa: 1.

Pelas três fórmulas:

    V(G) = E - N + 2
    V(G) = 10 - 9 + 2 = 3

    V(G) = P + 1
    V(G) = 2 + 1 = 3

    V(G) = R
    V(G) = 2 + 1 = 3

Complexidade ciclomática: 3.

O JaCoCo apresenta complexidade 6 para este método,
pois considera os desvios adicionais associados à
avaliação da expressão booleana no bytecode.

Para este trabalho, foi adotada a convenção do professor.

### 7.3. Conjunto-base de caminhos

| Caminho | Sequência de nós | Entrada | Esperado | Obtido | Status |
|---|---|---|---|---|---|
| PR1 | 1-2-3-5-7-8-9 | ALUNO, 0, false, false | true | true | Aprovado |
| PR2 | 1-2-3-5-6-8-9 | PROFESSOR, 3, false, false | false | true | Reprovado |
| PR3 | 1-2-3-4-9 | ALUNO, -1, false, false | IllegalArgumentException | IllegalArgumentException | Aprovado |

### 7.4. Testes associados

Classe: PodeRenovarTest.

| Caminho | Teste |
|---|---|
| PR1 | devePermitirAlunoSemRenovacoes |
| PR2 | deveImpedirProfessorComTresRenovacoes |
| PR3 | deveLancarExcecaoParaRenovacoesNegativasDeAluno |

PR1 estabelece o caminho de referência.

PR2 introduz o ramo verdadeiro do operador ternário,
representado pelo nó 5.

PR3 introduz o ramo verdadeiro da validação do nó 3.

Os três caminhos são linearmente independentes e cobrem
todas as arestas do grafo.

O caminho PR2 reproduz o defeito DEF-012, encontrado
na fase 1.

Os demais testes existentes também exercitam as condições
de reserva, atraso e limite de renovações.

Cobertura de ramos: 100% antes e depois.

## 8. Método multaTotalCentavos

### 8.1. Grafo de fluxo de controle

```mermaid
flowchart TD
    N1(["1 - Entrada"])
    N2["2 - exigirTipo(tipo)"]
    N3{"3 - Lista nula?"}
    N4["4 - Lançar IllegalArgumentException"]
    N5["5 - total = 0; i = 1"]
    N6{"6 - i < tamanho da lista?"}
    N7["7 - total += multaCentavos(tipo, lista[i]); i++"]
    N8{"8 - total > 10000?"}
    N9["9 - total = 5000"]
    N10["10 - return total"]
    N11(["11 - Saída"])

    N1 --> N2
    N2 --> N3
    N3 -->|V| N4
    N3 -->|F| N5
    N4 --> N11
    N5 --> N6
    N6 -->|V| N7
    N7 --> N6
    N6 -->|F| N8
    N8 -->|V| N9
    N8 -->|F| N10
    N9 --> N10
    N10 --> N11
```

O grafo representa a implementação fornecida,
inclusive a inicialização incorreta do índice em 1
e a atribuição de 5000 centavos quando o total
ultrapassa 10000 centavos.

### 8.2. Complexidade ciclomática

- Nós: 11.
- Arestas: 13.
- Nós predicados: 3.
- Regiões internas: 3.
- Região externa: 1.

Pelas três fórmulas:

    V(G) = E - N + 2
    V(G) = 13 - 11 + 2 = 4

    V(G) = P + 1
    V(G) = 3 + 1 = 4

    V(G) = R
    V(G) = 3 + 1 = 4

Complexidade ciclomática: 4.

### 8.3. Conjunto-base de caminhos

| Caminho | Sequência de nós | Entrada | Esperado | Obtido | Status |
|---|---|---|---|---|---|
| MT1 | 1-2-3-5-6-8-10-11 | ALUNO, [] | 0 | 0 | Aprovado |
| MT2 | 1-2-3-5-6-7-6-7-6-8-10-11 | ALUNO, [0,1,2] | 300 | 300 | Aprovado |
| MT3 | 1-2-3-5-6-7-6-7-6-7-6-8-9-10-11 | ALUNO, [0,30,30,1] | 10000 | 5000 | Reprovado |
| MT4 | 1-2-3-4-11 | ALUNO, null | IllegalArgumentException | IllegalArgumentException | Aprovado |

### 8.4. Testes associados

Classe: MultaTotalCentavosTest.

| Caminho | Teste |
|---|---|
| MT1 | deveRetornarZeroParaListaVazia |
| MT2 | deveSomarMultasDeVariosEmprestimos |
| MT3 | deveLimitarTotalAcimaDoTeto |
| MT4 | deveLancarExcecaoParaListaNula |

MT1 estabelece o caminho de referência sem execução
do corpo do laço.

MT2 introduz a execução do corpo do laço e seu retorno
ao nó de decisão.

MT3 introduz o ramo verdadeiro da decisão sobre o teto
da multa total.

MT4 introduz o ramo verdadeiro da validação da lista nula.

Os quatro caminhos são linearmente independentes e cobrem
todas as arestas do grafo.

O caminho MT3 reproduz o defeito DEF-017, encontrado
na fase 1.

Cobertura de ramos: 100% antes e depois.

## 9. Resumo da complexidade ciclomática

| Método | Nós | Arestas | Predicados | Regiões | V(G) |
|---|---:|---:|---:|---:|---:|
| multaCentavos | 9 | 10 | 2 | 3 | 3 |
| podeRenovar | 9 | 10 | 2 | 3 | 3 |
| multaTotalCentavos | 11 | 13 | 3 | 4 | 4 |

Total de caminhos do conjunto-base: 10.

Todos os caminhos selecionados possuem testes
automatizados correspondentes na suíte existente.

## 10. Cobertura final

Após a inclusão do teste CB-01, a suíte foi executada
novamente com mvn clean test.

| Indicador | Antes | Depois |
|---|---:|---:|
| Testes executados | 74 | 75 |
| Testes aprovados | 48 | 49 |
| Testes reprovados | 26 | 26 |
| Erros de execução | 0 | 0 |
| Testes ignorados | 0 | 0 |
| Cobertura de instruções | 100% | 100% |
| Cobertura de ramos | 97% | 100% |
| Ramos exercitados | 39/40 | 40/40 |

### 10.1. Cobertura final por classe

Dados extraídos de target/site/jacoco/jacoco.csv.

| Classe | Instruções cobertas | Ramos cobertos | Linhas cobertas |
|---|---:|---:|---:|
| RegrasBiblioteca | 183/183 | 40/40 | 49/49 |
| TipoUsuario | 34/34 | Não aplicável | 4/4 |
| Total | 217/217 | 40/40 | 53/53 |

### 10.2. Observação sobre os relatórios

A primeira tabela geral apresentada registrava 204 instruções
e 50 linhas, enquanto a tabela final registrou 217 instruções
e 53 linhas.

A causa dessa diferença não foi determinada.

O git diff confirmou que somente PodeEmprestarTest.java
foi alterado, com seis linhas adicionadas.

Os resultados de cobertura de ramos permaneceram comparáveis:
39 de 40 inicialmente e 40 de 40 ao final.

### 10.3. Evidência de versionamento

Branch: feature/caixa-branca.

Commit: dddef38.

Mensagem:

    test: atingir 100% de cobertura de ramos com caixa-branca

## 11. Defeitos encontrados

Os 18 registros de defeitos da fase 1 foram preservados.

A execução da fase 2 reproduziu as mesmas 26 falhas
de testes da fase anterior.

O novo teste de caixa-branca foi aprovado e não revelou
um novo defeito.

A inspeção do código permitiu compreender as causas
de divergências anteriormente observadas.

Nenhum defeito novo foi registrado exclusivamente
na fase 2.

## 12. Reprodução dos resultados

Executar na pasta kit-fase1:

    mvn clean test

Relatório de execução dos testes:

    target/surefire-reports

Relatório HTML de cobertura:

    target/site/jacoco/index.html

Relatório CSV de cobertura:

    target/site/jacoco/jacoco.csv

## 13. Conclusão

A suíte de testes de caixa-preta já apresentava elevada
cobertura estrutural do código disponibilizado.

A análise de caixa-branca permitiu identificar um ramo
não exercitado e acrescentar um teste específico para
completar a cobertura.

Foram elaborados os três grafos de fluxo de controle,
calculadas as respectivas complexidades ciclomáticas
pelas três fórmulas e identificados dez caminhos
linearmente independentes com testes correspondentes.

A cobertura final atingiu 100% das instruções e dos
ramos da classe RegrasBiblioteca.

Cobertura completa não implica ausência de defeitos.
As 26 falhas permanecem como evidências das divergências
entre a implementação e a especificação funcional.

O código-fonte original do professor foi preservado.
