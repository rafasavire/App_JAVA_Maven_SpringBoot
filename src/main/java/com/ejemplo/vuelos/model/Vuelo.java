package com.ejemplo.vuelos.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "vuelos")
public class Vuelo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "hora_salida", nullable = false, length = 20)
    private String horaSalida;

    @Column(name = "origen", nullable = false, length = 100)
    private String origen;

    @Column(name = "hora_llegada", nullable = false, length = 20)
    private String horaLlegada;

    @Column(name = "destino", nullable = false, length = 100)
    private String destino;

    public Vuelo() {
    }

    public Vuelo(String horaSalida, String origen, String horaLlegada, String destino) {
        this.horaSalida = horaSalida;
        this.origen = origen;
        this.horaLlegada = horaLlegada;
        this.destino = destino;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getHoraSalida() {
        return horaSalida;
    }

    public void setHoraSalida(String horaSalida) {
        this.horaSalida = horaSalida;
    }

    public String getOrigen() {
        return origen;
    }

    public void setOrigen(String origen) {
        this.origen = origen;
    }

    public String getHoraLlegada() {
        return horaLlegada;
    }

    public void setHoraLlegada(String horaLlegada) {
        this.horaLlegada = horaLlegada;
    }

    public String getDestino() {
        return destino;
    }

    public void setDestino(String destino) {
        this.destino = destino;
    }
}
