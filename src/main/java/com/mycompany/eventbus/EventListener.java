package com.mycompany.eventbus;

@FunctionalInterface
public interface EventListener<T> {
    void onEvent(T event);
}