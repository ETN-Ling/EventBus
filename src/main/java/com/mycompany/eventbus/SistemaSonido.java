package com.mycompany.eventbus;

public class SistemaSonido implements EventListener<BandaTocandoEvent> {

    public SistemaSonido(EventBus eventBus) {
        eventBus.suscribir(BandaTocandoEvent.class, this);
    }
    
    @Override
    public void onEvent(BandaTocandoEvent event) {
        System.out.println("[SistemaDeSonido] Ajustando ecualizador para: " 
            + event.getNombreCancion() + " de " + event.getNombreBanda());
    }
}
