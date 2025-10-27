package com.mycompany.eventbus;

import java.util.List;

public class Cocina implements EventListener<PedidoRealizadoEvent>, EventPublisher {

    private final EventBus eventBus;

    public Cocina(EventBus eventBus) {
        this.eventBus = eventBus;
        eventBus.suscribir(PedidoRealizadoEvent.class, this);
    }

    @Override
    public void onEvent(PedidoRealizadoEvent event) {
        List<String> items = event.getItems();
        items.stream()
            .filter(item -> !item.toLowerCase().contains("cerveza") && !item.toLowerCase().contains("vino"))
            .forEach(plato -> prepararComida(event.getPedidoId(), plato));
    }

    private void prepararComida(String pedidoId, String plato) {
        System.out.println("[Cocina] Preparando comida: " + plato);
        new Thread(() -> {
            try {
                Thread.sleep(5000); // Simula preparación
                ComidaPreparadaEvent preparado = new ComidaPreparadaEvent(pedidoId, plato);
                publicarEvento(preparado);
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

