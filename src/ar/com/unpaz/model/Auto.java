package ar.com.unpaz.model;

public class Auto extends Vehiculo {

	public Auto(String patente, String marca, double cantidadCombustible) {
		super(patente, marca, cantidadCombustible);
	}

	@Override
	public boolean avanzar(double km) {
	    if (km <= 0 || cantidadCombustible * 10 < km) {
	        return false;
	    } 
	    else {
	        cantidadCombustible -= (km / 10);
	        cantidadCombustible = Math.round(cantidadCombustible * 100.0) / 100.0;
	        return true;
	    }
	}
	@Override
	public String tipoDeVehiculo() {
		return "Auto";
		
	}

}
