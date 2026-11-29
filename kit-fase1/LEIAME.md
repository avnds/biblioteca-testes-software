
# Projeto de Teste de Software — Biblioteca

## Requisitos

- JDK 17 ou superior.
- Maven.
- Git.

## Estrutura

- src/main/java: código-fonte disponibilizado pelo professor.
- src/test/java: testes automatizados em JUnit 5.
- PLANO-DE-TESTES.md: planejamento dos testes de caixa-preta.
- CAIXA-BRANCA.md: análise estrutural, grafos e cobertura.
- DEFEITOS.md: registro dos defeitos identificados.
- USO-DE-IA.md: registro da utilização de inteligência artificial.
- pom.xml: configuração Maven, JUnit e JaCoCo.

## Execução dos testes

Na pasta kit-fase1, execute:

    mvn clean test

## Relatórios

Resultados dos testes:

    target/surefire-reports

Relatório HTML de cobertura:

    target/site/jacoco/index.html

Relatório CSV de cobertura:

    target/site/jacoco/jacoco.csv

No Windows, para abrir o relatório HTML:

    start "" "target\site\jacoco\index.html"

## Resultados ao final da fase 2

| Indicador | Resultado |
|---|---:|
| Testes executados | 75 |
| Testes aprovados | 49 |
| Testes reprovados | 26 |
| Erros de execução | 0 |
| Cobertura de instruções | 100% |
| Cobertura de ramos | 100% |

As falhas são esperadas, pois o sistema contém defeitos.

O Maven está configurado para continuar a execução
mesmo quando existem falhas de asserção.

Os resultados esperados são definidos pela especificação
do Anexo A, e não pelo comportamento incorreto do sistema.

O código-fonte do professor foi preservado.
