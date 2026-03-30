package com.sample.core.domain;

import com.sample.core.enums.EstadoEnum;

public class Rodado{
	
	 private int id;
	    private String patente;
	    private String color;

	    private com.sample.core.enums.caja caja;
	    private com.sample.core.enums.EstadoEnum estadoEnum;
	    private com.sample.core.enums.Consumo consumo;
	    private com.sample.core.enums.tipoVehiculo tipoVehiculo;
	
	public void Caja() {
		
	}


public Rodado(int id, String patente, String color,
              com.sample.core.enums.caja caja, EstadoEnum estadoEnum,
              com.sample.core.enums.Consumo consumo, com.sample.core.enums.tipoVehiculo tipoVehiculo) {

    this.id = id;
    this.patente = patente;
    this.color = color;
    this.caja = caja;
    this.estadoEnum = estadoEnum;
    this.consumo = consumo;
    this.tipoVehiculo = tipoVehiculo;
}


public int getId() {
	return id;
}


public void setId(int id) {
	this.id = id;
}


public String getPatente() {
	return patente;
}


public void setPatente(String patente) {
	this.patente = patente;
}


public String getColor() {
	return color;
}


public void setColor(String color) {
	this.color = color;
}


public com.sample.core.enums.caja getCaja() {
	return caja;
}


public void setCaja(com.sample.core.enums.caja caja) {
	this.caja = caja;
}


public com.sample.core.enums.EstadoEnum getEstadoEnum() {
	return estadoEnum;
}


public void setEstadoEnum(com.sample.core.enums.EstadoEnum estadoEnum) {
	this.estadoEnum = estadoEnum;
}


public com.sample.core.enums.Consumo getConsumo() {
	return consumo;
}


public void setConsumo(com.sample.core.enums.Consumo consumo) {
	this.consumo = consumo;
}


public com.sample.core.enums.tipoVehiculo getTipoVehiculo() {
	return tipoVehiculo;
}


public void setTipoVehiculo(com.sample.core.enums.tipoVehiculo tipoVehiculo) {
	this.tipoVehiculo = tipoVehiculo;
}

	
}
