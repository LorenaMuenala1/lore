package com.programacion.avanzada.concurrencia.impl;

import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.RecursiveTask;

public class ProductoEscalar  extends RecursiveTask<Integer> {

        private static final int TAMANO_MINIMO = 100;

        private final int[] v1;
        private final int[] v2;
        private final int inicio;
        private final int fin;

        public ProductoEscalar(int[] v1, int[] v2) {
            this(v1, v2, 0, v1.length);
        }

        private ProductoEscalar(int[] v1, int[] v2, int inicio, int fin) {
            this.v1 = v1;
            this.v2 = v2;
            this.inicio = inicio;
            this.fin = fin;
        }

        @Override
        protected Integer compute() {
            int tamaño = fin - inicio;

            // Caso base (secuencial)
            if (tamaño <= TAMANO_MINIMO) {
                int suma = 0;
                for (int i = inicio; i < fin; i++) {
                    suma += v1[i] * v2[i];
                }
                return suma;
            }

            // División del problema
            int mitad = inicio + tamaño / 2;

            ProductoEscalar izquierda = new ProductoEscalar(v1, v2, inicio, mitad);

            ProductoEscalar derecha = new ProductoEscalar(v1, v2, mitad, fin);

            izquierda.fork();
            int sumaDerecha = derecha.compute();
            int sumaIzquierda = izquierda.join();

            return sumaIzquierda + sumaDerecha;
        }

        public static int calcular(int[] v1, int[] v2) {
            ForkJoinPool pool = new ForkJoinPool();
            return pool.invoke(new ProductoEscalar(v1, v2));
        }

}
