package com.mycompany.eventbus;

import java.util.List;

public class SistemaPedidos implements EventPublisher {

    private final EventBus eventBus;

    public SistemaPedidos(EventBus eventBus) {
        this.eventBus = eventBus;
    }

    @Override
    public void publicarEvento(Object event) {
        eventBus.publicar(event);
    }

    public void realizarPedido(String mesaId, String pedidoId, List<String> items) {
        System.out.println("[SistemaDePedidos] Pedido recibido de Mesa " + mesaId + ": " + items);
        PedidoRealizadoEvent evento = new PedidoRealizadoEvent(mesaId, pedidoId, items);
        publicarEvento(evento);
    }
}

