import java.math.BigDecimal;

import com.example.Estudiante;
import com.example.Facultad;
import com.example.Genero;
import com.example.LocalDate;

void main() {
	/* ejemplo del tipo Bit decimal, especialmente creado para alamcenar
	 * curency (moneda)*/
	BigDecimal salario;
	
	salario = new BigDecimal(3500.45);
		
// Imprimir el salario como en java 25, io.println("El salario es: " + salario);
	IO.println("El salario es: " + salario);
	

	// Creación de tres estudiantes: dos hombres y una mujer.
	Estudiante estudiante1 = new Estudiante(
			"Carlos",
			"Mendoza",
			"Ruiz",
			Genero.HOMBRE,
			6,
			new LocalDate(),
			new LocalDate(),
			Facultad.INFORMATICA,
			new BigDecimal("1200.00"));

	Estudiante estudiante2 = new Estudiante(
			"Lucía",
			"Fernández",
			"Torres",
			Genero.MUJER,
			5,
			new LocalDate(),
			new LocalDate(),
			Facultad.BIOLOGIA,
			new BigDecimal("950.50"));

	Estudiante estudiante3 = new Estudiante(
			"Diego",
			"Ramírez",
			"Soto",
			Genero.HOMBRE,
			7,
			new LocalDate(),
			new LocalDate(),
			Facultad.INGENIERIA,
			new BigDecimal("0.00"));

	IO.println(estudiante1);
	IO.println(estudiante2);
	IO.println(estudiante3);
}
