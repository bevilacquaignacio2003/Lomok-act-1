package org.example;

public class main {
    public static void main(String[] args) {
        Persona p1 = new Persona();
        p1.setNombre("Emilia");
        p1.setEdad(18);

        Persona p2 = new Persona("Ignacio", 21);

        System.out.println("Persona 1: " + p1);
        System.out.println("Persona 2: " + p2);
    }
}
