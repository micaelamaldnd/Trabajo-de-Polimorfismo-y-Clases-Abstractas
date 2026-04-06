package ar.com.unpaz.inicio;

import java.util.ArrayList;
import java.util.List;

import ar.com.unpaz.model.*;

public class Main {

	public static void main(String[] args) {
		
		Auto auto1 = new Auto("PEQ001", "Volkswagen", 5);
		

		Camion camion1 = new Camion("AA123AA", "Volvo", 10);
		
		
		Moto moto1 = new Moto("JUS003", "Kawasaki", 4);
		

        List<Vehiculo> vehiculos = new ArrayList<Vehiculo>();
        
		vehiculos.add(auto1);
		vehiculos.add(camion1);
        vehiculos.add(moto1);
		
        for (Vehiculo vehiculo : vehiculos) {

            System.out.println("Tipo de vehiculo: " + vehiculo.tipoDeVehiculo());
            System.out.println("Patente del vehiculo: " + vehiculo.getPatente());

            boolean pudoAvanzar = vehiculo.avanzar(50);

            if (pudoAvanzar) {
                System.out.println("El vehiculo avanzó exitosamente!");
            } 
            else {
            	System.out.println("El vehiculo no avanzó correctamente...");
            }

            System.out.println("Combustible restante: " + vehiculo.getCantidadCombustible() + "L");
            System.out.println("--------------------------------------");

        }
        
	}

}
