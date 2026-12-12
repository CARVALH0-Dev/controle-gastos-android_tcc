# controle-gastos-android_tcc

Nome: Lucas Carvalho Cerqueira 

Turma: G101662

Tema: Controle de Gastos Pessoais

## Requisitos Funcionais

- **RF01:** O app deve permitir, validar e cadastrar uma despesa com dados válidos.
- **RF02:** O app deve validar que a descrição da despesa é obrigatória, impedindo textos vazios ou em branco.
- **RF03:** O app deve validar que o valor da despesa foi informado, rejeitando valores nulos.
- **RF04:** O app deve armazenar descrição, valor e data em cada despesa cadastrada.
- **RF05:** O app deve listar as despesas salvas no SQLite na tela principal.
- **RF06:** O app deve permitir buscar por id e editar os dados de uma despesa existente.
- **RF07:** O app deve pedir confirmação ao usuário antes de excluir uma despesa.

## Matriz de Rastreabilidade

| Requisito | Classe(s) | Teste |
| :--- | :--- | :--- |
| **RF01** | `DespesaValidador`, `DAO`, `form_despesa` | `DespesaValidadorTest.dadosValidospassa` |
| **RF02** | `DespesaValidador`, `DadosInvalidosExeception`, `form_despesa`, `DetalheDespesaActivity` | `DespesaValidadorTest.descricaoEmBranco` |
| **RF03** | `DespesaValidador`, `DadosInvalidosExeception`, `form_despesa`, `DetalheDespesaActivity` | `DespesaValidadorTest.valorNulo` |
| **RF04** | `Despesa`, `DbHelper` | `DespesaTest.criacaoDespesa_dadosCorretos` |
| **RF05** | `MainActivity`, `DespesaAdapter`, `DAO` | Verificação manual (usa Android/SQLite) |
| **RF06** | `DetalheDespesaActivity`, `DAO` | Verificação manual (usa Android/SQLite) |
| **RF07** | `DetalheDespesaar e cadastrar uma deActivity`, `DAO` | Verificação manual (usa Android/SQLite) |

## Como Rodar o App

1. Clone este repositório ou abra a pasta do projeto no **Android Studio**.
2. Aguarde a sincronização do **Gradle** (o projeto usa Java 11 e `minSdk` 24).
3. Selecione um emulador Android (API 24 ou superior) ou conecte um celular com a depuração USB ativada.
4. Clique em **Run 'app'** (ou pressione `Shift + F10`) para instalar e abrir o aplicativo.

## Defeito Encontrado e Corrigido com o Depurador

- Ao abrir a tela de edição de uma despesa e clicar em Salvar com o campo de valor vazio ou com texto inválido, o aplicativo fechava sozinho com `NumberFormatException` em vez de exibir a mensagem de validação para o usuário.
- No listener do botão `btDetalSalvar` em `DetalheDespesaActivity.java` (e na falta de validação de texto vazio/não numérico em `DespesaValidador.java`), a conversão `Double.parseDouble(Val)` era executada **antes** do bloco `try` e **antes** da chamada a `DespesaValidador.validar(Des, Val)`. Com um breakpoint nessa linha pelo depurador do Android Studio, foi possível observar que `Val` chegava como `""` (string vazia) e estourava a exceção antes de entrar no `try/catch`.
- Como foi corrigido:
    1. Em `DetalheDespesaActivity.java`, a chamada `DespesaValidador.validar(Des, Val)` foi movida para **dentro** do bloco `try` e **antes** de `d.setValor(Double.parseDouble(...))`.
    2. Em `DespesaValidador.java`, a validação de `valorTexto` foi ajustada para rejeitar também strings vazias, textos não numéricos e valores menores ou iguais a zero, lançando `DadosInvalidosExeception`.