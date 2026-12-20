# Exercício 01 — Controle de Contas e Permissões (Java POO)

Prática de encapsulamento, composição e validação de regras de negócio em Java, simulando controle de permissões (`ADMIN`, `OPERADOR`, `LEITURA`) sobre operações bancárias.

## Estrutura
- `src/exercicio01_contas/classes/Usuario.java` — perfil, estado (`ativo`), promoção e verificação de escrita.
- `src/exercicio01_contas/classes/ContaBancaria.java` — titularidade, saldo, depósitos, saques e consulta com validação de `ator`.
- `src/exercicio01_contas/main/Main.java` — bateria de testes dos cenários válidos e bloqueios.

## O que foi validado
- Bloqueio de saque para perfil sem permissão de escrita (LEITURA).
- Bloqueio de saque por saldo insuficiente e depósito de valor não positivo.
- Bloqueio de operações para usuário inativo (desativar()).
Proteção contra referência nula (ator == null).

## Como executar
```bash
javac -d out src/exercicio01_contas/classes/*.java src/exercicio01_contas/main/Main.java
java -cp out exercicio01_contas.main.Main
