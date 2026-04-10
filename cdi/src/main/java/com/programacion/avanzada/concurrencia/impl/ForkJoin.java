package com.programacion.avanzada.concurrencia.impl;

import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.RecursiveTask;

public class ForkJoin extends RecursiveTask<Integer> {

    public static final int TAMANO_MINIMO =100;

    final int v1[];
    final int v2[];

    private int inicio;
    private int fin;

    public ForkJoin(int v1[],int v2[]){
        this(v1,v2,0,v1.length);
    }

    public ForkJoin(int v1[],int v2[], int b, int fin){
        this.v1 = v1;
        this.v2 = v2;
        this.inicio = b;
        this.fin = fin;
    }

    public static Integer productoEscalar(int v1[],int v2[]){

        if(v1.length != v2.length){
            throw new IllegalArgumentException("los vectores deben tener el mismo parámetro");
        }
        ForkJoin task = new ForkJoin(v1,v2);
        ForkJoinPool pool = new ForkJoinPool();
        return pool.invoke(task);
    }

    public Integer productoSerial(){
        int suma= 0;
        for(int i= inicio; i<fin; i++){
            suma += v1[i]*v2[i];
        }
        return suma;
    }

    @Override
    protected Integer compute() {
        int tamanio = fin-inicio;
        if(tamanio<TAMANO_MINIMO){
            return productoSerial();
        }else{
            int mitad = inicio+tamanio/2;
            ForkJoin izq = new ForkJoin(v1,v2,inicio,mitad);
            ForkJoin der = new ForkJoin(v1,v2,mitad, fin);

            izq.fork();
            int resulDer = der.compute();
            int resulIzq = izq.join();

            return resulDer + resulIzq;

        }
    }

}