package com.mycompany.eventbus;

public final class BebidaServidaEvent {
    private final String mesaId;
    private final String bebida;

    public BebidaServidaEvent(String mesaId, String bebida) {
        this.mesaId = mesaId;
        this.bebida = bebida;
    }

    public String getMesaId() {
        return mesaId;
    }

    public String getBebida() {
        return bebida;
    }

    @Override
    public String toString() {
        return "BebidaServidaEvent{" +
                "mesaId='" + mesaId + '\'' +
                ", bebida='" + bebida + '\'' +
                '}';
    }
}