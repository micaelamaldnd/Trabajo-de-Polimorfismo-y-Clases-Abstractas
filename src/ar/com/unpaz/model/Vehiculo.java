package ar.com.unpaz.model;

public abstract class Vehiculo {
	private String patente;
	private String marca;
	protected double cantidadCombustible;
	
	
	public Vehiculo (String patente, String marca, double cantidadCombustible) {
		this.patente = patente;
		this.marca = marca;
		this.cantidadCombustible = cantidadCombustible;
	}
	
	
	public abstract boolean avanzar(double km);
	public abstract String tipoDeVehiculo();
	
	
	public String getPatente() {
		return patente;
	}
	public void setPatente(String patente) {
		this.patente = patente;
	}
	public String getMarca() {
		return marca;
	}
	public void setMarca(String marca) {
		this.marca = marca;
	}
	public double getCantidadCombustible() {
		return cantidadCombustible;
	}
	public void setCantidadCombustible(double cantidadCombustible) {
		this.cantidadCombustible = cantidadCombustible;
	}
	
}
