package com.programacion.avanzada.concurrencia.impl;

import java.util.Arrays;
import java.util.stream.IntStream;

public class MainForkJoin {
    public static void main(String[] args) {
        int total = 1_000;

        int[] v1 = IntStream.rangeClosed(1, total).toArray();
        int[] v2 = IntStream.rangeClosed(1, total).toArray();

        System.out.println("Procesadores: " +Runtime.getRuntime().availableProcessors());
        var ret1= ForkJoin.productoEscalar(v1,v2);
        System.out.println("producto escalar = " + ret1);

    }
}
