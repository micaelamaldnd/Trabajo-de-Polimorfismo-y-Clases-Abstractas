package ar.com.unpaz.model;

public class Moto extends Vehiculo{


	public Moto(String patente, String marca, double cantidadCombustible) {
		super(patente, marca, cantidadCombustible);
	}

	@Override
	public boolean avanzar(double km) {
	    if (km <= 0 || cantidadCombustible * 20 < km) {
	        return false;
	    } 
	    else {
	        cantidadCombustible -= (km / 20);
	        cantidadCombustible = Math.round(cantidadCombustible * 100.0) / 100.0;
	        return true;
	    }
	}

	@Override
	public String tipoDeVehiculo() {
		return "Moto";
	}

}
