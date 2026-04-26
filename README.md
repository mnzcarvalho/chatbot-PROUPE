# Chatbot de Atendimento ao Cidadão

Chatbot inteligente para atendimento ao cidadão, utilizando IA com RAG para fornecer respostas atualizadas em tempo real.
> **Versão 1.2** - Com Interface Gráfica (GUI)

## Sobre o Projeto

Projeto desenvolvido para demonstrar integração com APIs de IA e construção de chatbot com RAG. Aprendendo a consumir APIs JSON utilizando **Java puro com HttpClient**, antes de avançar para frameworks como Spring Boot. O chatbot integra-se com:

- **Google Gemini API** para processamento de linguagem natural
- **Serper API** para busca em tempo real (RAG)

O sistema utiliza **RAG (Retrieval Augmented Generation)** para obter informações atualizadas da web antes de gerar respostas.

## Objetivos

- Aplicar conhecimentos de programação Java em um projeto prático
- Aprender consumo de APIs REST com HttpClient nativo
- Demonstrar integração com IA para atendimento ao cidadão
- Criar utilidade para a comunidade de Arcoverde
- Introduzir conceitos de RAG (Retrieve Augmented Generation)

## Tecnologias

| Tecnologia | Descrição |
|-----------|----------|
| Java 25 | Linguagem de programação (HttpClient nativo) |
| Google Gemini API 2.5 Flash | Motor de IA para processamento de linguagem natural |
| Serper API | Busca em tempo real (RAG) |
| Swing | Interface gráfica nativa Java |
| Gson | Biblioteca para parsing JSON |
| Maven | Gerenciador de dependências (opcional) |


##  Impacto

- Automatiza o acesso a informações públicas
- Reduz necessidade de atendimento manual
- Demonstra aplicação prática de IA em serviços reais
## Pré-requisitos

- Java 25 instalado
- Conta no Google AI Studio (para gerar API Key do Gemini)
- Conta no Serper.dev (para gerar API Key de busca)
- Acesso à internet

## Configuração

### 1. Clone o projeto
```bash
git clone <repo-url>
cd chatbot
```

### 2. Configure as API Keys
```bash
cp config.properties.example config.properties
```

Edite o arquivo `config.properties`:

```properties
api.key=SUA_API_KEY_GEMINI
model=gemini-2.5-flash
serper.key=SUA_API_KEY_SERPER
```

#### Obter API Keys

**Google Gemini:**
1. Acesse https://aistudio.google.com
2. Faça login com sua conta Google
3. Vá em "Get API Key"
4. Clique em "Create API Key"
5. Copie a chave gerada

**Serper API (busca em tempo real):**
1. Acesse https://serper.dev
2. Crie uma conta gratuita
3. Vá em API Keys
4. Copie a API Key (gratuito: 1,000 buscas/mês)

### 3. Compile
```bash
javac -d target/classes -cp "lib/gson-2.10.1.jar" src/main/java/chatbot/**/*.java
```

### 4. Execute
```bash
java -cp "target/classes;lib/gson-2.10.1.jar" chatbot.Main
```

### Ou com Maven (opcional)
```bash
mvn compile exec:java
```

## 🔍 Busca em Tempo Real (RAG)

Este projeto utiliza **RAG (Retrieval Augmented Generation)** para fornecer informações atualizadas ao usuário.

### Como Funciona

1. Usuário faz uma pergunta
2. Sistema envia a pergunta para a **Serper API** buscar informações atuais na web
3. Resultados da busca são inseridos no prompt do **Gemini**
4. Gemini responde com informações em tempo real

### Por que usar RAG?

- Modelos de IA têm conhecimento limitado a uma data específica
- Gemini 2.5 Flash KnowCutoff: 2023
- Com RAG, o chatbot pode responder sobre eventos de 2026

### Exemplo de Uso

```
Você: qual a data do São João de Arcoverde 2026?
Chatbot: O São João de Arcoverde em 2026 cambiaráo de 13 a 28 de junho.
     serão 16 dias de programação...
```

## Como Usar

Ao iniciar o chatbot, digite suas dúvidas sobre serviços públicos de Arcoverde:

```
Olá! Sou o assistente virtual de Arcoverde.
Posso ajudar com dúvidas sobre serviços públicos da cidade.
Digite 'sair' para encerrar ou 'limpar' para apagar o histórico.

Você: quais restaurantes estão abertos em arcoverde?
Chatbot: [resposta com informações atualizadas da web]

Você: onde consigo uma pousada em arcoverde?
Chatbot: [resposta com informações atualizadas da web]
```

### Comandos Disponíveis

| Comando | Descrição |
|---------|-----------|
| `sair` | Encerra o programa e salva o histórico |
| `limpar` | Apaga todo o histórico de conversa |

## Estrutura do Projeto

```
chatbot/
├── config.properties          # Configurações (NÃO commitar)
├── config.properties.example # Modelo de configuração
├── pom.xml                 # Maven (opcional)
├── src/main/java/chatbot/
│   ├── Main.java              # Ponto de entrada CLI
│   ├── ChatGui.java          # Ponto de entrada GUI
│   ├── api/
│   │   ├── GeminiClient.java  # Cliente HTTP do Gemini
│   │   ├── SerperClient.java # Cliente HTTP de busca (RAG)
│   │   └── DeepSeekClient.java # Cliente DeepSeek (opcional)
│   ├── model/
│   │   ├── GeminiRequest.java
│   │   ├── GeminiResponse.java
│   │   ├── ChatMessage.java
│   │   ├── SearchRequest.java  # Modelo para busca
│   │   └── SearchResponse.java # Modelo para resposta de busca
│   ├── service/
│   │   └── ChatService.java  # Lógica de negócio + RAG
│   ├── storage/
│   │   └── FileStorage.java  # Persistência JSON
│   └── ui/
│       └── ChatFrame.java   # Interface Gráfica Swing
├── lib/                    # Bibliotecas externas
├── data/                    # Histórico de conversas
└── target/classes/        # Arquivos compilados
```

## Como Executar

### Interface de Linha de Comando (CLI)
```bash
java -cp "target/classes;lib/gson-2.10.1.jar" chatbot.Main
```

### Interface Gráfica (GUI)
```bash
java -cp "target/classes;lib/gson-2.10.1.jar" chatbot.ChatGui
```

### Via IntelliJ
1. Run > Run Configurations
2. + > Application
3. Para CLI: chatbot.Main
   Para GUI: chatbot.ChatGui
4. Run

## Limitações da Versão 1.2

- API Keys gratuitas com limite de uso
- Persistência local simples (arquivo JSON)
- Sem tratamento avançado de erros
- Sem testes automatizados

## Resultados Esperados

- [x] Interface de linha de comando (CLI)
- [x] Interface gráfica (GUI)
- [x] Integração com IA (Gemini)
- [x] Busca em tempo real (RAG)

## Licença

### "Tokens da API esgotados"
Significa que a quota gratuita diária foi atingida. Aguarde até o dia seguinte ou crie uma nova API Key no Google AI Studio.

### "Search failed with status 429"
A taxa de busca está sendo limitada. Aguarde alguns segundos entre as solicitações.

### "API Key não encontrada"
Verifique se o arquivo `config.properties` existe e contém as chaves corretas:
- `api.key` (Gemini)
- `serper.key` (Serper)

### "Erro de conexão"
Verifique sua conexão com a internet.

## Licença

MIT License

---

Desenvolvido como atividade de extensão - Curso de Análise e Desenvolvimento de Sistemas.