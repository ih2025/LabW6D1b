package com.ironhack.animals;

public class Cacatua {

    // Static variable
    public static int cantidadMinimaCacahuetes = 100;

    // Instance variable
    private String name;

    // Constructor
    public Cacatua(String name) {
        this.name = name;
    }

    // Static method
    public static String saySomething() {
        return "Cacatúa cacahuete!";
    }

    // Getter
    public String getName() {
        return name;
    }
}
