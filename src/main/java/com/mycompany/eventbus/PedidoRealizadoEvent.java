package com.mycompany.eventbus;

import java.util.List;

public final class PedidoRealizadoEvent {
    private final String mesaId;
    private final String pedidoId;
    private final List<String> items;

    public PedidoRealizadoEvent(String mesaId, String pedidoId, List<String> items) {
        this.mesaId = mesaId;
        this.pedidoId = pedidoId;
        this.items = List.copyOf(items); // inmutable
    }

    public String getMesaId() {
        return mesaId;
    }

    public String getPedidoId() {
        return pedidoId;
    }

    public List<String> getItems() {
        return items;
    }

    @Override
    public String toString() {
        return "PedidoRealizadoEvent{" +
                "mesaId='" + mesaId + '\'' +
                ", pedidoId='" + pedidoId + '\'' +
                ", items=" + items +
                '}';
    }
}
