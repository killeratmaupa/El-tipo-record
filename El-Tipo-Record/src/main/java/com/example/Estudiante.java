/* el tipo record no lo busques en la documentacion de java 8
 * porque es posterior
 * 
 * automatiza todo lo que normalmente hacemos con una clase bien diseñada
 * que :
 * 1 -automaticamente las  propiedades les ponen modificador de acceso privado 
 * 2  genera los metodos de acceso con el mismko nombre que las propiedades del record.solo los equivalentes a los getters
 * 3 genera los construcctores sin parametro y el que incluye todos los campos del record
 * 4 genera los metodos to string(), equals and hashcode()

 *entonces ¡ya no se necesitan las clases?
 *rta: si , se siguen necesitando en aquellas situaciones donde sea necesario modificar el objeto creado, porque el Record es INMUTABLE
 *(una vez creado no se puede moficar)
 *
 *el record si puede implementar interfaces (NO hemos estudiado las interfac)
 *el record es pecialmente util para todos los DTOs (Data Transfer OBjects)
 *que tampoco hemos estudiado
 *en pprincipio para nada pero si uktilizas elpatron builder del LOmbok te facilita la creacion o instaancion*/
package com.example;

import java.math.BigDecimal;

import lombok.Builder;

@Builder


public record Estudiante(String nombre,
		String apellido1,
		String apellido2,
		Genero genero,
		int totalAsignaturas,
		LocalDate fechaAlta,
		LocalDate fechaNacimiento,
		Facultad facultad,
		BigDecimal beca)
		
	 {

}
