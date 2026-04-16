package com.tarea3.ces2.model;

import com.tarea3.ces2.enums.Rango;
import com.tarea3.ces2.enums.Region;
import java.util.ArrayDeque;
import java.util.Deque;

public class Coach {
    private String nombre;
    private Rango rango;
    private Region region;
    private int torneosGanados;
    private Deque<Leyenda> miembrosClan;

    public Coach() {
        this.miembrosClan = new ArrayDeque<>();
    }

    public Coach(String nombre, Rango rango, Region region, int torneosGanados) {
        this.nombre = nombre;
        this.rango = rango;
        this.region = region;
        this.torneosGanados = torneosGanados;
        this.miembrosClan = new ArrayDeque<>();
    }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public Rango getRango() { return rango; }
    public void setRango(Rango rango) { this.rango = rango; }
    public Region getRegion() { return region; }
    public void setRegion(Region region) { this.region = region; }
    public int getTorneosGanados() { return torneosGanados; }
    public void setTorneosGanados(int torneosGanados) { this.torneosGanados = torneosGanados; }
    public Deque<Leyenda> getMiembrosClan() { return miembrosClan; }
    public void setMiembrosClan(Deque<Leyenda> miembrosClan) { this.miembrosClan = miembrosClan; }
}