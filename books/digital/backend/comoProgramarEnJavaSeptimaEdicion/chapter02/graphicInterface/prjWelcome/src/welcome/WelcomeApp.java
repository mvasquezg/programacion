/*Libro: Como Programar en Java Septima Edición
 *Autor(es): Paul J. Deitel y Harvey M. Deitel. 
 *Capitulo 2: Introducción a las aplicaciones en Java
 *01.-Primer programa en Java (pag. 36): Imprime un texto en pantalla en modo gráfico
 *   
 *
 *Para compilar en paquetes desde la consola debes colocarte dentro de la carpeta del proyecto, para este ejemplo:
 *  prjWelcome
 * y ejecutar la siguiente linea de comando: javac -sourcepath ./src/ -d ./bin/ ./src/directory/Aplication.java
 * para este ejemplo sería: 
 * javac -sourcepath ./src/ -d ./bin/ ./src/welcome/WelcomeApp.java
 *
 *Para ejecutar el aplicativo sería con la siguiente linea de comando: java -cp bin/ directory.Application
 *Para este ejemplo sería:
 *java -cp bin/ welcome.WelcomeApp         
*/
package welcome;

import javax.swing.JFrame;

import welcome.view.frame.WelcomeFrame;

public class WelcomeApp{

    public static void main(String[] args){      
            WelcomeFrame welcomeFrame=new WelcomeFrame();
            
            welcomeFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }//end main

}//end class
