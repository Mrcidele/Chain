package logsystem;

import java.time.LocalDateTime;

public class LogMessage {
    private final String nivel;
    private final String mensagem;
    private final LocalDateTime timestamp;

    public LogMessage(String nivel, String mensagem, LocalDateTime timestamp) {
        this.nivel = nivel;
        this.mensagem = mensagem;
        this.timestamp = timestamp;
    }

    public String getNivel() {
        return nivel;
    }

    public String getMensagem() {
        return mensagem;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    @Override
    public String toString() {
        return "[" + timestamp + "] " + nivel + ": " + mensagem;
    }
}
