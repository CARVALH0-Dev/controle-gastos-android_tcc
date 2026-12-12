# controle-gastos-android_tcc

Nome: Lucas Carvalho Cerqueira 

Turma: G101662

Tema: Controle de Gastos Pessoais

## Capturas de tela e Vídeo pra facilita seu Trampo


## Vídeo - Recomendado

https://github.com/user-attachments/assets/6842d5e5-b91a-4473-997d-27218fb85860


## Capturas
<img width="463" height="960" alt="2026-12-12-163442_hyprshot" src="https://github.com/user-attachments/assets/4c86eb6b-5718-4e0b-9372-f5c36f9d55af" />
<img width="615" height="1011" alt="2026-12-12-163431_hyprshot" src="https://github.com/user-attachments/assets/daedc420-9bca-4284-86a4-38ecc4180aa8" />
<img width="1228" height="758" alt="2026-12-12-163417_hyprshot" src="https://github.com/user-attachments/assets/8d13dd35-0053-47c7-b4c1-7796617a94dd" />
<img width="456" height="987" alt="2026-12-12-163412_hyprshot" src="https://github.com/user-attachments/assets/7d756f08-5192-4620-b150-d4604c65d31e" />
<img width="526" height="922" alt="2026-12-12-163356_hyprshot" src="https://github.com/user-attachments/assets/ba937b9a-5a01-4e66-b23a-4e1f412b3bf4" />
<img width="507" height="987" alt="2026-12-12-163349_hyprshot" src="https://github.com/user-attachments/assets/bd310eaa-3949-413f-931b-b7154adb89c8" />
<img width="442" height="956" alt="2026-12-12-163319_hyprshot" src="https://github.com/user-attachments/assets/855d9d64-9bcc-45b2-ab32-77d9169b814c" />
<img width="505" height="950" alt="2026-12-12-163249_hyprshot" src="https://github.com/user-attachments/assets/029be955-0374-45f1-ba6b-17c54dab76dd" />
<img width="612" height="969" alt="2026-12-12-163236_hyprshot" src="https://github.com/user-attachments/assets/bb381d9b-78fd-4bcb-9144-ef044b6f3f1e" />

## Defeito corrigido com depurador
<img width="1840" height="982" alt="2026-12-12-165028_hyprshot" src="https://github.com/user-attachments/assets/b458800e-2c49-4286-a2d4-15086cb455ad" />

<img width="1080" height="2400" alt="defeito_corrigido_validacao_valor" src="https://github.com/user-attachments/assets/bcb01676-433f-4af2-aee0-4c024dcc5083" />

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
| **RF07** | `DetalheDespesaActivity`, `DAO` | Verificação manual (usa Android/SQLite) |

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
