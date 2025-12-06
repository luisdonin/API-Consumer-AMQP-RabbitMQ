package br.td.edu.utfpr.tsi.listener;

import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class Listener {
    @RabbitListener(queues = "transacoes")
    public void listen(String message) {
        processarTransacao(message);
    }

    private void processarTransacao(String message) {
        System.out.println("Transação recebida: " + message);
    }
}

