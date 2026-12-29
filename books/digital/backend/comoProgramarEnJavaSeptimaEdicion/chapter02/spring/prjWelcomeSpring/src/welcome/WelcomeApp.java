/*Libro: Como Programar en Java Septima Edición
 *Autor(es): Paul J. Deitel y Harvey M. Deitel. 
 *Capitulo 2: Introducción a las aplicaciones en Java
 *01.-Primer programa en Java (pag. 36): Imprime un texto en pantalla en consola con Spring, sin IDE.       
 *Para compilar desde la consola, se posiciona en la raiz del proyecto y ejecuta el siguiente comando:  ../prjProyect$ javac -cp "libs/*" -sourcepath src -d ./bin/ src/com/Application.java
 *
 *Para este ejemplo quedaría:   
 *prjWelcomeSpring$ javac -cp "libs/*" -sourcepath src -d ./bin/ src/welcome/WelcomeApp.java 
 * 
 *Y para ejecutarlo deberia ser con el siguiente comando: /prjProyect$ java -cp "bin:libs/*" com.Application
 *
 *Para este ejemplo quedaría:    
 *prjWelcomeSpring$ java -cp "bin:libs/*" welcome.WelcomeApp   
*/

package welcome;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;


import welcome.controller.WelcomeController;
  
public class WelcomeApp{
    
    public static void main(String[] args){
        ClassPathXmlApplicationContext context = new ClassPathXmlApplicationContext("Beans.xml");
        
        WelcomeController welcomeController = (WelcomeController) context.getBean("welcomeController");

        welcomeController.getMessage();
        
    }//end main    

}//end WelcomeApp
