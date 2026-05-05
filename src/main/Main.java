package main;

import modelo.Carro;
import modelo.Moto;

public class Main {

    public static void main(String[] args) {

        Carro carro1 = new Carro("Toyota", "Corolla", 4);
        Moto moto1 = new Moto("Yamaha", "R15", "Deportiva");

        carro1.mostrarInfo();
        System.out.println();

        moto1.mostrarInfo();
    }
}
