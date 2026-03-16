package polimorfismo.persona;

/**
 * Representa un tipo de persona: administrativo.
 */

public class Administrativo extends Persona {

	String puesto;
	String aÃ±os;
	String edificio;

	public Administrativo(String nombre, String apellido, int edad, String sexo, double peso, double altura,
			String direccion, String puesto, String aÃ±os, String edificio) {
		super(nombre, apellido, edad, sexo, peso, altura, direccion);
		this.puesto = puesto;
		this.aÃ±os = aÃ±os;
		this.edificio = edificio;
	}

	public String getPuesto() {
		return puesto;
	}

	public String getAÃ±os() {
		return aÃ±os;
	}

	public String getEdificio() {
		return edificio;
	}

	public void setPuesto(String puesto) {
		this.puesto = puesto;
	}

	public void setAÃ±os(String aÃ±os) {
		this.aÃ±os = aÃ±os;
	}

	public void setEdificio(String edificio) {
		this.edificio = edificio;
	}

}
