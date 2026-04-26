# Chatbot de Atendimento ao Cidadão

Chatbot em Java que consome API de IA para responder dúvidas sobre serviços públicos da cidade de Arcoverde-PE.

> **Versão 1.0** - Protoipado em desenvolvimento

## Sobre o Projeto

Este projeto foi desenvolvido como atividade de extensão para aprender a consumir APIs JSON utilizando **Java puro com HttpClient**, antes de avançar para frameworks como Spring Boot. O chatbot integra-se com a API do Google Gemini para fornecer respostas contextualizadas sobre serviços públicos locais.

## Objetivos

- Aplicar conhecimentos de programação Java em um projeto prático
- Aprender consumo de APIs REST comHttpClient nativo
- Demonstrar integração com IA para atendimento ao cidadão
- Criar utilidade para a comunidade de Arcoverde

## Tecnologias

| Tecnologia | Descrição |
|-----------|----------|
| Java 25 | Linguagem de programação (HttpClient nativo) |
| Google Gemini API | Motor de IA para processamento de linguagem natural |
| Gson | Biblioteca para parsing JSON |
| Maven | Gerenciador de dependências (opcional) |

## Pré-requisitos

- Java 25 instalado
- Conta no Google AI Studio (para gerar API Key)
- Acesso à internet

## Configuração

### 1. Clone o projeto
```bash
git clone <repo-url>
cd chatbot
```

### 2. Configure a API Key
```bash
cp config.properties.example config.properties
```

Edite o arquivo `config.properties` e adicione sua API Key do Google Gemini:

```properties
api.key=SUA_API_KEY_AQUI
model=gemini-2.0-flash
```

Para obter uma API Key gratuita:
1. Acesse https://aistudio.google.com
2. Faça login com sua conta Google
3. Vá em "Get API Key"
4. Clique em "Create API Key"
5. Copie a chave gerada

### 3. Compile (sem Maven)
```bash
javac -d out -cp "lib/gson-2.10.1.jar" src/main/java/chatbot/**/*.java
```

### 4. Execute
```bash
java -cp "out;lib/gson-2.10.1.jar" chatbot.Main
```

### Ou com Maven (opcional)
```bash
mvn compile exec:java
```

## Como Usar

Ao iniciar o chatbot, digite suas dúvidas sobre serviços públicos de Arcoverde:

```
Olá! Sou o assistente virtual de Arcoverde.
Posso ajudar com dúvidas sobre serviços públicos da cidade.
Digite 'sair' para encerrar ou 'limpar' para apagar o histórico.

Você: quais restaurantes estão abertos em arcoverde?
Chatbot: [resposta do Gemini]

Você: onde consigo uma pousada em arcoverde?
Chatbot: [resposta do Gemini]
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
│   ├── Main.java              # Ponto de entrada
│   ├── api/
│   │   └── GeminiClient.java  # Cliente HTTP da API
│   ├── model/
│   │   ├── GeminiRequest.java
│   │   ├── GeminiResponse.java
│   │   └── ChatMessage.java
│   ├── service/
│   │   └── ChatService.java  # Lógica de negócio
│   └── storage/
│       └── FileStorage.java  # Persistência JSON
├── lib/                    # Bibliotecas
└── data/                   # Histórico de conversas
```

## Limitações da Versão 1.0

- Interface apenas via linha de comando
- Sem contexto específico da cidade (responde baseado em conhecimento geral)
- API Key gratuita com limite de uso diário
- Persistência local simples (arquivo JSON)
- Sem tratamento avançado de erros
- Sem testes automatizados

## Roadmap (Próximas Versões)

- [ ] Interface gráfica (GUI)
- [ ] Contexto específico de Arcoverde (RAG)
- [ ] Mais fontes de dados (prefeituras, serviços)
- [ ] Histórico persistente em banco de dados
- [ ] Deploy em servidor
- [ ] Testes unitários
- [ ] Tratamento de erros robusto

## Erros Comuns

### "Tokens da API esgotados"
Significa que a cota gratuita diária foi atingida. Aguarde até o dia seguinte ou crie uma nova API Key no Google AI Studio.

### "API Key não encontrada"
Verifique se o arquivo `config.properties` existe e contém a chave correta.

### "Erro de conexão"
Verifique sua conexão com a internet.

## Licença

MIT License

---

Desenvolvido como atividade de extensão - Curso de Análise e Desenvolvimento de Sistemas.