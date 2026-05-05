package modelo;

public class Moto extends Vehiculo {
    private String tipo;

    public Moto(String marca, String modelo, String tipo) {
        super(marca, modelo);
        this.tipo = tipo;
    }

    @Override
    public void mostrarInfo() {
        System.out.println("Moto ");
        super.mostrarInfo();
        System.out.println("Tipo: " + tipo);
    }
}