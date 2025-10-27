package com.mycompany.eventbus;

public class PanelLED {

    public PanelLED(EventBus eventBus) {

        // Pedido realizado
        eventBus.suscribir(PedidoRealizadoEvent.class, event ->
            System.out.println("[PANEL LED] ¡Nuevo pedido en Mesa " + event.getMesaId() + "!")
        );

        // Bebida servida
        eventBus.suscribir(BebidaServidaEvent.class, event ->
            System.out.println("[PANEL LED] Bebida servida en Mesa " + event.getMesaId() + ": " + event.getBebida())
        );

        // Comida preparada
        eventBus.suscribir(ComidaPreparadaEvent.class, event ->
            System.out.println("[PANEL LED] Comida lista del pedido " + event.getPedidoId() + ": " + event.getPlato())
        );

        // Banda tocando
        eventBus.suscribir(BandaTocandoEvent.class, event ->
            System.out.println("[PANEL LED] Banda tocando ¡" + event.getNombreBanda() + 
                " está tocando '" + event.getNombreCancion() + "'!")
        );
    }
}

