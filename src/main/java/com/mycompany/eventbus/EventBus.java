package com.mycompany.eventbus;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

public class EventBus {

    private final Map<Class<?>, List<EventListener<?>>> listeners = new ConcurrentHashMap<>();

    public <T> void suscribir(Class<T> tipoEvento, EventListener<T> listener) {
        listeners
            .computeIfAbsent(tipoEvento, k -> new CopyOnWriteArrayList<>())
            .add(listener);
    }

    public <T> void desuscribir(Class<T> tipoEvento, EventListener<T> listener) {
        List<EventListener<?>> suscriptores = listeners.get(tipoEvento);
        if (suscriptores != null) {
            suscriptores.remove(listener);
        }
    }

    @SuppressWarnings("unchecked")
    public <T> void publicar(T evento) {
        Class<?> tipoEvento = evento.getClass();
        List<EventListener<?>> suscriptores = listeners.get(tipoEvento);
        if (suscriptores != null && !suscriptores.isEmpty()) {
            for (EventListener<?> listener : suscriptores) {
                ((EventListener<T>) listener).onEvent(evento);
            }
        }
    }
}