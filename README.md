# Sistema de Processamento de Logs (Chain of Responsibility)

Este pequeno projeto demonstra um sistema de processamento de logs usando o padrão Chain of Responsibility.

Estrutura e comportamento:

- `LogMessage` - representa uma mensagem de log (nivel, mensagem, timestamp)
- `LogHandler` - interface com método `processarLog`
- `BaseLogHandler` - implementação base para encadeamento
- `DebugHandler` - processa apenas `DEBUG` e escreve no console
- `InfoHandler` - processa apenas `INFO` e armazena em memória (lista)
- `WarningHandler` - processa apenas `WARNING` e escreve em `logs/warnings.txt`
- `ErrorHandler` - processa apenas `ERROR` e simula envio de e-mail (console)

Como executar (Windows PowerShell):

```powershell
javac -d out src/main/java/logsystem/*.java
java -cp out logsystem.Main
```

Após execução, verifique:
- Saída do console para DEBUG e mensagens de simulação de e-mail/armazenamento.
- Arquivo `logs/warnings.txt` para mensagens WARNING.
