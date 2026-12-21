package com.example.demo;

import java.util.Objects;

import org.springframework.stereotype.Component;

@Component
public class ej4_Anuncio {

	private String nombre;
	private String asunto;
	private String descripcion;

	public ej4_Anuncio() {
	}

	public ej4_Anuncio(String nombre, String asunto, String descripcion) {
		this.nombre = nombre;
		this.asunto = asunto;
		this.descripcion = descripcion;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getAsunto() {
		return asunto;
	}

	public void setAsunto(String asunto) {
		this.asunto = asunto;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	@Override
	public String toString() {
		return "Anuncio [nombre=" + nombre + ", asunto=" + asunto + ", descripcion=" + descripcion + "]";
	}

	@Override
	public int hashCode() {
		return Objects.hash(asunto, descripcion, nombre);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		ej4_Anuncio other = (ej4_Anuncio) obj;
		return Objects.equals(asunto, other.asunto) && Objects.equals(descripcion, other.descripcion)
				&& Objects.equals(nombre, other.nombre);
	}

}
