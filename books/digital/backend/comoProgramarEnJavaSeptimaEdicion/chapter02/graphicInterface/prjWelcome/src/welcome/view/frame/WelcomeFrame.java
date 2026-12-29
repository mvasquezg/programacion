/*Libro: Como Programar en Java Septima Edición
 *Autor(es): Paul J. Deitel y Harvey M. Deitel. 
 *Capitulo 2: Introducción a las aplicaciones en Java
 *01.-Primer programa en Java (pag. 36): Imprime un texto en pantalla en modo gráfico
 *Creando el Frame o ventana
*/

package welcome.view.frame;  

//Importando paquetes del API java
import javax.swing.JFrame;

//Importando paquete creado
import welcome.view.panel.WelcomePanel;


public class WelcomeFrame extends JFrame{
    private WelcomePanel welcomePanel=new WelcomePanel();    

    public WelcomeFrame(){      
            setTitle("Programa que da la bienvenida a Java");
            setBounds(300, 300, 650, 450);
            setVisible(true);

            add(welcomePanel);
    }//end WelcomeFrame

}//end class
