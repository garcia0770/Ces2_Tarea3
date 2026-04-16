package com.tarea3.ces2.model;

import com.tarea3.ces2.enums.Rango;
import com.tarea3.ces2.enums.Region;
import java.util.Stack;
import java.util.function.Function;

public class Leyenda {
    private String nombre;
    private Rango rango;
    private Region region;
    private Stack<Integer> kos;

    public Leyenda() {
        this.kos = new Stack<>();
    }

    public Leyenda(String nombre, Rango rango, Region region) {
        this.nombre = nombre;
        this.rango = rango;
        this.region = region;
        this.kos = new Stack<>();
    }

    public void registrarPartida(int numKOs) {
        this.kos.push(numKOs);
    }

    public void verTotalKOs(Function<Leyenda, Integer> funcionSuma) {
        int total = funcionSuma.apply(this);
        System.out.println("[INFO] " + this.nombre + " tiene un total de " + total + " KOs.");
    }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public Rango getRango() { return rango; }
    public void setRango(Rango rango) { this.rango = rango; }
    public Region getRegion() { return region; }
    public void setRegion(Region region) { this.region = region; }
    public Stack<Integer> getKos() { return kos; }
    public void setKos(Stack<Integer> kos) { this.kos = kos; }
}