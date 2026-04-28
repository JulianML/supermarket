package com.pruebas.pruebasBatch;


import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.ArrayList;

@SpringBootApplication
public class ClaseEntrevistaApplication {
    public static void main(String[] args) {
        runCacheSimulation();
    }

    public static void runCacheSimulation() {
        int[] accessSequence = {1, 2, 3, 4, 1, 2, 5, 1, 2, 3, 4, 5};
        ArrayList<Integer> cache = new ArrayList<>();
        for(int i : accessSequence){
            if(cache.size() < 3){
                cache.add(i);
            }else{
                cache.remove(0);
                cache.add(i);
            }
            System.out.println(cache);
        }
    }

}


/**
 * recorrer el array
 * iteración 0: qué hay en la caché
 * iteración 1: en la caché habrá un 2
 * int[] accessSequence = {1, 2, 3, 4, 1, 2, 5, 1, 2, 3, 4, 5};
 *
 * int cacheSize = 3;
 *
 * está: hit
 * no está: niss
 *
 * interpretar una caché ON en java en tiempos O1
 * thundering storm
 * */