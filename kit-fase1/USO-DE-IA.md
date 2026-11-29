
# Registro de Uso de Inteligência Artificial

## 1. Ferramenta utilizada

- Ferramenta: ChatGPT (OpenAI).
- Finalidade: apoio ao planejamento, elaboração,
  revisão e documentação dos testes de software.

## 2. Atividades realizadas com auxílio da IA

### 2.1 Planejamento dos testes

A IA foi utilizada para auxiliar na interpretação
da especificação funcional (Anexo A), identificação
de classes de equivalência, análise de valores-limite
e organização dos casos de teste.

### 2.2 Elaboração dos testes automatizados

A IA auxiliou na elaboração e revisão de testes
JUnit 5 para os métodos:

- prazoDias()
- limiteEmprestimos()
- dataDevolucao()
- multaCentavos()
- podeEmprestar()
- podeRenovar()
- multaTotalCentavos()

Os testes foram executados no ambiente local
utilizando Maven.

### 2.3 Análise dos resultados

As saídas dos testes foram apresentadas à IA
para auxiliar na comparação entre resultados
esperados e obtidos.

Foram identificadas divergências em relação
à especificação, registradas como DEF-001
até DEF-018.

### 2.4 Documentação

A IA auxiliou na organização e redação dos arquivos:

- PLANO-DE-TESTES.md
- DEFEITOS.md
- USO-DE-IA.md

### 2.5 Git e GitHub

A IA forneceu orientações para:

- Criação de branches.
- Preparação de commits.
- Envio de alterações ao GitHub.
- Criação de Pull Requests.
- Integração das alterações à branch main.

## 3. Verificação dos resultados

As sugestões da IA foram utilizadas como apoio
ao desenvolvimento da atividade.

Os testes foram executados localmente e os
resultados foram conferidos com base na
especificação funcional fornecida.

As falhas identificadas foram mantidas nos
testes, sem alteração dos valores esperados
para forçar sua aprovação.

## 4. Limites do uso da IA

A IA não foi utilizada para descompilar o JAR
nem para acessar a implementação interna da
biblioteca.

A avaliação foi conduzida pela interface
pública disponibilizada, conforme a abordagem
de testes de caixa-preta.


## 5. Uso de IA na fase 2 — Caixa-branca

### 5.1. Solicitações realizadas

O ChatGPT foi utilizado para auxiliar nas seguintes atividades:

- Interpretação dos requisitos da fase 2.
- Análise dos relatórios de cobertura do JaCoCo.
- Identificação do ramo não exercitado em podeEmprestar.
- Elaboração do teste complementar CB-01.
- Construção dos grafos de fluxo de controle.
- Cálculo da complexidade ciclomática pelas três fórmulas.
- Seleção dos caminhos linearmente independentes.
- Associação dos caminhos aos testes existentes.
- Elaboração e revisão da documentação.
- Orientação sobre commits e branches.

### 5.2. Sugestões aproveitadas

Foram aproveitados o teste complementar, os grafos
em Mermaid, os cálculos de complexidade ciclomática,
as tabelas de caminhos e a estrutura da documentação.

### 5.3. Verificação e ajustes

Os testes foram executados localmente com Maven.

A hipótese sobre o ramo não coberto foi confirmada
pela execução do novo teste e pelo relatório do JaCoCo.

A complexidade ciclomática foi calculada conforme
a convenção estabelecida pelo professor, sem contar
separadamente os operadores && e ||.

Foi observada uma diferença entre as contagens
de instruções e linhas dos relatórios inicial e final.
A causa não foi determinada e a ressalva foi
registrada em CAIXA-BRANCA.md.

O Git confirmou que apenas o arquivo de testes
foi alterado durante a complementação da cobertura.

Nenhum resultado esperado foi modificado para
forçar a aprovação dos testes.

O código-fonte original de RegrasBiblioteca
foi preservado.

## 6. Uso de IA na fase 3 — TDD

### 6.1. Solicitações realizadas

O ChatGPT foi usado para interpretar as regras R1 a R8
do enunciado, planejar os ciclos de TDD e implementar
e verificar cada ciclo de FilaReservas.

### 6.2. Sugestões aproveitadas

Foram aproveitados os testes JUnit 5, a implementação
com filas separadas para professores e alunos e a
busca compartilhada entre a consulta de posição e
a verificação de duplicidade. Os testes de entradas
inválidas foram parametrizados por operação.

### 6.3. Verificação e ajustes

Cada teste novo foi executado antes da implementação.
Os commits red contêm apenas os testes e os commits
green contêm a implementação correspondente. A busca
compartilhada foi registrada em um commit refactor
após a consulta de posição.

Na primeira tentativa do green da regra de visitantes,
a edição não foi aplicada ao arquivo. A alteração foi
corrigida e os testes foram executados novamente
antes do commit.

A execução completa pelo Maven teve 96 testes.
Os 21 casos de FilaReservas passaram. As 26 falhas
já registradas nos testes de RegrasBiblioteca foram
reproduzidas, sem erros de execução.
