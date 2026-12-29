/*Libro: Como Programar en Java Septima Edición
 *Autor(es): Paul J. Deitel y Harvey M. Deitel. 
 *Capitulo 2: Introducción a las aplicaciones en Java
 *01.-Primer programa en Java (pag. 36): Imprime un texto en pantalla en SpringBoot
 *Clase main
*/

package welcome;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class PrjWelcomeSpringBootApplication {

	public static void main(String[] args) {
		SpringApplication.run(PrjWelcomeSpringBootApplication.class, args);
	}

}
