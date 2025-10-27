package com.mycompany.eventbus;

import java.util.List;

public class GolemAlquimico {

    public static void main(String[] args) {

        EventBus eventBus = new EventBus();
        SistemaPedidos sistemaPedidos = new SistemaPedidos(eventBus);
        Barra barra = new Barra(eventBus);
        Cocina cocina = new Cocina(eventBus);
        Banda banda = new Banda(eventBus);
        SistemaSonido sonido = new SistemaSonido(eventBus);
        PanelLED panel = new PanelLED(eventBus);

        System.out.println("=== Bienvenid@ a la Taberna El Gólem Alquímico ===");
        sistemaPedidos.realizarPedido("Mesa 5", "Pedido-123", List.of("Cerveza", "Hamburguesa"));
        sistemaPedidos.realizarPedido("Mesa 3", "Pedido-124", List.of("Vino", "Pizza"));
        banda.tocarCancion("Los Seguidores de Dijkstra", "El Algoritmo del Amor", 180);

        try {
            Thread.sleep(10000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        System.out.println("=== Fin de la simulación ===");
    }
}
