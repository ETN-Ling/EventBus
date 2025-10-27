package com.mycompany.eventbus;

import java.util.List;

public class Barra implements EventListener<PedidoRealizadoEvent>, EventPublisher {

    private final EventBus eventBus;

    public Barra(EventBus eventBus) {
        this.eventBus = eventBus;
        eventBus.suscribir(PedidoRealizadoEvent.class, this);
    }

    @Override
    public void onEvent(PedidoRealizadoEvent event) {
        List<String> items = event.getItems();
        items.stream()
            .filter(item -> item.toLowerCase().contains("cerveza") || item.toLowerCase().contains("vino"))
            .forEach(bebida -> prepararBebida(event.getMesaId(), bebida));
    }

    private void prepararBebida(String mesaId, String bebida) {
        System.out.println("[Barra] Preparando bebida: " + bebida + " para Mesa " + mesaId);
        new Thread(() -> {
            try {
                Thread.sleep(2000); // Simula preparación
                BebidaServidaEvent servido = new BebidaServidaEvent(mesaId, bebida);
                publicarEvento(servido);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }).start();
    }

    @Override
    public void publicarEvento(Object event) {
        eventBus.publicar(event);
    }
}
