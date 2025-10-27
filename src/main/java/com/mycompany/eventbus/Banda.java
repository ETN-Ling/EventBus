package com.mycompany.eventbus;

public class Banda implements EventPublisher {

    private final EventBus eventBus;

    public Banda(EventBus eventBus) {
        this.eventBus = eventBus;
    }

    @Override
    public void publicarEvento(Object event) {
        eventBus.publicar(event);
    }

    public void tocarCancion(String nombreBanda, String nombreCancion, int duracionSegundos) {
        new Thread(() -> {
            System.out.println("[Banda] 🎵 " + nombreBanda + " está tocando: " + nombreCancion);
            BandaTocandoEvent evento = new BandaTocandoEvent(nombreBanda, nombreCancion, duracionSegundos);
            publicarEvento(evento);
        }).start();
    }
}
