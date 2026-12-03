# Controle Remoto Residencial — Padrão Command

Solução da questão **Controle Remoto Residencial** (Lista de Exercícios Avaliativa II — Padrões de Projetos Orientados a Objetos, IFPE Campus Belo Jardim).

## Como executar

```bash
javac -d out Main.java comandos/*.java controle/*.java dispositivos/*.java
java -cp out Main
```

> A execução gera o arquivo `backup_comandos.dat` na pasta atual, usado para restaurar os comandos após a pane elétrica.

## Histórico de Prompts (IA) e Ajustes Realizados

### Etapa 1 — Modelagem dos Receivers (dispositivos)
- **Prompt utilizado:**
  > *"Estou implementando o padrão Command em Java para um controle remoto residencial com 7 dispositivos, Sound, TV, CeilingFan, GarageDoor, Hottub, Light e SecurityControl. Não me dê o código pronto; me passe o passo a passo de como modelar inicialmente os Receivers seguindo os métodos do diagrama de classes."*
- **Ajuste realizado:** Criamos o pacote `dispositivos` com as 7 classes, cada uma implementando os métodos do diagrama e imprimindo a ação no console. Em `CeilingFan`, usamos as constantes `HIGH`, `MEDIUM`, `LOW` e `OFF` para o atributo `speed`.
- **Commit correspondente:** `implementa os 7 dispositivos (Receivers) conforme diagrama de classes`

### Etapa 2 — Interface `Command` com `execute()`, `store()` e `load()`
- **Prompt utilizado:**
  > *"Agora me dê o passo a passo (sem código pronto) de como definir a interface Command com suporte aos métodos execute(), store() e load() para salvar e recarregar comandos em disco usando serialização do Java."*
- **O que a IA sugeriu vs. por que não serviu totalmente:**
  - A IA sugeriu que `store()` abrisse o arquivo em modo *append* (`new FileOutputStream(arquivo, true)`) e gravasse cada comando com um novo `ObjectOutputStream`, e que `load()` lesse objetos em laço até encontrar `EOFException`.
  - **Por que o ajuste melhora a solução:** Cada novo `ObjectOutputStream` escreve um cabeçalho de *stream* no meio do arquivo, então a leitura falhava com `StreamCorruptedException` a partir do segundo comando. Alteramos `store()` para carregar o histórico existente com `load()`, adicionar o comando atual à lista e regravar a **lista inteira** de uma vez; `load()` passou a ler um único objeto `List<Command>` (retornando lista vazia se o arquivo não existir ou estiver vazio). Também foi preciso marcar todos os dispositivos como `Serializable`, já que os comandos guardam referências a eles e são serializados junto.
- **Commits correspondentes:**
  - `cria interface Command com execute, store e load via serializacao`
  - `implementa Serializable nos dispositivos e corrige StreamCorruptedException no store/load`

### Etapa 3 — Comandos concretos
- **Prompt utilizado:**
  > *"Me passe o passo a passo sem código pronto de como implementar os comandos concretos para todos os 7 dispositivos, mantendo o código simples e exercitando todos os métodos do diagrama."*
- **Ajuste realizado:** Criamos 19 comandos no pacote `comandos` (ligar/desligar, velocidades do ventilador, subir/descer/parar o portão, CD/DVD/rádio no som etc.). Os comandos de `TV`, `Sound` e `Hottub` recebem pelo construtor os parâmetros de configuração (canal, volume, temperatura) e encadeiam as chamadas ao dispositivo.
- **Commit correspondente:** `implementa comandos concretos para os 7 dispositivos`

### Etapa 4 — Invoker (`ControleRemoto`)
- **Prompt utilizado:**
  > *"Me dê o passo a passo (sem código pronto) de como construir o Invoker ControleRemoto que registra comandos em slots, executa cada comando salvando no disco com store(), e restaura tudo após uma pane elétrica chamando load()."*
- **O que a IA sugeriu vs. por que não serviu totalmente:**
  - A IA sugeriu apenas um array de `Command` com `setCommand`, `pressionarBotao` e `restaurarAposPane`, sem tratar slots vazios nem índices inválidos.
  - **Por que o ajuste melhora a solução:** Pressionar um botão sem comando causaria `NullPointerException`. Aplicamos o padrão **Null Object** com a classe `NoCommand`, usada para preencher todos os slots na criação do controle; ela sobrescreve `store()` para não gravar comandos vazios no backup. Adicionamos ainda `validarSlot()` (lança `IllegalArgumentException` para índices fora do intervalo) e `limparBackup()` para remover o arquivo de execuções anteriores.
- **Commits correspondentes:**
  - `cria Invoker ControleRemoto com execucao, store e restauracao`
  - `adiciona NoCommand (Null Object) e validacoes no ControleRemoto`

### Etapa 5 — Demonstração
- **Prompt utilizado:**
  > *"Me passe o passo a passo (sem código pronto) para escrever uma classe Main que simule a configuração de todos os 7 dispositivos pelo controle remoto, uma pane elétrica que derruba o controle em memória e a restauração completa via load()."*
- **Ajuste realizado:** A `Main` pressiona o slot 9 (vazio) para validar o `NoCommand`, e o arquivo `backup_comandos.dat` foi adicionado ao `.gitignore`.
- **Commit correspondente:** `adiciona Main simulando operacao normal, pane eletrica e restauracao`
