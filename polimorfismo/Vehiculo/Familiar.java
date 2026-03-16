package polimorfismo.Vehiculo;

/**
 * Representa un tipo de vehiculo: familiar.
 */

public class Familiar extends Vehiculo {
    int puertas;

    public Familiar(String matricula, String marca, String modelo,int puertas) {
        super(matricula, marca, modelo);
        this.puertas = puertas;
    }

    public int getPuertas() {
        return this.puertas;
    }

    public void setPuertas(int puertas) {
        this.puertas = puertas;
    }

}