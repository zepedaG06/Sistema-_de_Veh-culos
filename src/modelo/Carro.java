package modelo;

public class Carro extends Vehiculo {
    private int numeroPuertas;

    public Carro(String marca, String modelo, int numeroPuertas) {
        super(marca, modelo);
        this.numeroPuertas = numeroPuertas;
    }

    @Override
    public void mostrarInfo() {
        System.out.println("Carro");
        super.mostrarInfo();
        System.out.println("Puertas: " + numeroPuertas);
    }
}
