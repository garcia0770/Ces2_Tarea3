package com.tarea3.ces2.controller;

import com.tarea3.ces2.model.*;
import com.tarea3.ces2.enums.*;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import java.util.*;
import java.util.function.Function; // IMPORTANTE: Corrige el error de la imagen 2

@Controller
public class BrawlhallaController {

    // --- MÉTODO PARA CREAR 4 COACHES CON 5 JUGADORES CADA UNO ---
    private List<Coach> generarEstructuraCompleta() {
        List<Coach> listaCoaches = new ArrayList<>();
        Random rand = new Random();
        String[] nombresCoaches = {"Sandstorm", "Boomie", "Pavelski", "Cosolix"};
        String[] nombresLeyendas = {
            "Mordex", "Nix", "Val", "Diana", "Asuri", "Koji", "Bödvar", "Orion", "Artemis", "Mirage", 
            "Wu Shang", "Petra", "Ragnir", "Barraza", "Ember", "Azoth", "Jhala", "Kor", "Ulgrim", "Teros"
        };

        Region[] regiones = Region.values();
        int indexJ = 0;

        for (String nCoach : nombresCoaches) {
            Coach coach = new Coach(nCoach, Rango.DIAMOND, regiones[rand.nextInt(regiones.length)], 20);
            for (int i = 0; i < 5; i++) {
                Leyenda l = new Leyenda(nombresLeyendas[indexJ], Rango.DIAMOND, regiones[rand.nextInt(regiones.length)]);
                for (int j = 0; j < 5; j++) { l.registrarPartida(rand.nextInt(12) + 1); }
                coach.getMiembrosClan().add(l);
                indexJ++;
            }
            listaCoaches.add(coach);
        }
        return listaCoaches;
    }

    @GetMapping("/Vista1")
    public String verPunto1(Model model) {
        model.addAttribute("titulo", "Punto 1: 4 Coaches y sus Escuadras");
        model.addAttribute("listaCoaches", generarEstructuraCompleta());
        return "Vista1";
    }

    @GetMapping("/Vista2")
    public String verPunto2(Model model) {
        List<Coach> coaches = generarEstructuraCompleta();
        
        // 1. Juntamos a todos los jugadores de los 4 coaches en una sola lista
        List<Leyenda> todosLosJugadores = new ArrayList<>();
        for (Coach c : coaches) {
            todosLosJugadores.addAll(c.getMiembrosClan());
        }

        // 2. Procesamos con ListIterator
        List<String> listaConInfo = new ArrayList<>();
        ListIterator<Leyenda> lit = todosLosJugadores.listIterator();
        while (lit.hasNext()) {
            Leyenda l = lit.next();
            listaConInfo.add(l.getNombre() + " (" + l.getRegion() + ")");
        }

        // 3. Procesamos con Iterator normal (para la segunda caja)
        List<String> listaConIterator = new ArrayList<>();
        Iterator<Leyenda> it = todosLosJugadores.iterator();
        while (it.hasNext()) {
            Leyenda l = it.next();
            listaConIterator.add("Leyenda: " + l.getNombre() + " | Status: Activo");
        }

        model.addAttribute("titulo", "Punto 2: Recorrido con Iteradores");
        model.addAttribute("resListIterator", listaConInfo);
        model.addAttribute("resIterator", listaConIterator); // Esto es lo que te salía vacío

        return "Vista2";
    }

    @GetMapping("/Vista3")
    public String verPunto3(Model model) {
        List<Coach> coaches = generarEstructuraCompleta();
        // PUNTO 3: Filtrar solo BRAZIL usando Streams
        List<String> filtrados = coaches.stream()
                .flatMap(c -> c.getMiembrosClan().stream())
                .filter(l -> l.getRegion() == Region.BRAZIL)
                .map(l -> l.getNombre() + " - Región: " + l.getRegion())
                .toList();
        model.addAttribute("titulo", "Punto 3: Programación Funcional (Filtro Brazil)");
        model.addAttribute("nombresBrazileros", filtrados);
        return "Vista3";
    }

    @GetMapping("/Vista4")
    public String verPunto4(Model model) {
        Leyenda l = generarEstructuraCompleta().get(0).getMiembrosClan().peek();
        // PUNTO 4: Interfaz Function
        Function<Leyenda, Integer> sumarKOs = (j) -> j.getKos().stream().mapToInt(Integer::intValue).sum();
        model.addAttribute("titulo", "Punto 4: Interfaz Function");
        model.addAttribute("nombreJugador", l.getNombre());
        model.addAttribute("totalSumado", sumarKOs.apply(l));
        return "Vista4";
    }

    @GetMapping("/Vista5")
    public String verPunto5(Model model) {
        Leyenda l = generarEstructuraCompleta().get(0).getMiembrosClan().peek();
        Function<Leyenda, Integer> funcion = (j) -> j.getKos().stream().mapToInt(Integer::intValue).sum();
        // PUNTO 5: Llamar al método interno del jugador
        l.verTotalKOs(funcion);
        model.addAttribute("titulo", "Punto 5: Método verTotalKOs");
        model.addAttribute("leyenda", l);
        model.addAttribute("total", funcion.apply(l));
        return "Vista5";
    }
}