package com.ironhack.animals;

public class CacatuaDriver {
    public static void main(String[] args) {

        // Create a Cacatua instance
        Cacatua bird = new Cacatua("Lola");

        // Display the result
        System.out.println("La cacatúa se llama " + bird.getName() +
                ", dice '" + Cacatua.saySomething() +
                "' y lo mínimo para que se calle son " +
                Cacatua.cantidadMinimaCacahuetes + " cacahuetes.");
    }
}

