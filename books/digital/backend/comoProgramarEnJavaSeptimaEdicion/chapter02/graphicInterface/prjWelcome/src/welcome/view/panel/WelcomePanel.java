/*Libro: Como Programar en Java Septima Edición
 *Autor(es): Paul J. Deitel y Harvey M. Deitel. 
 *Capitulo 2: Introducción a las aplicaciones en Java
 *01.-Primer programa en Java (pag. 36): Imprime un texto en pantalla en modo gráfico
 *Creando el Panel donde se pintará el mensaje
*/

package welcome.view.panel;  

//Importando paquetes del API java
import javax.swing.JLabel;
import javax.swing.JPanel;


public class WelcomePanel extends JPanel{
    
    private JLabel jLblMessage=new JLabel("¡Bienvenido a la programación en Java!, desde una interfaz gráfica");    
    
    public WelcomePanel(){      
            add(jLblMessage);
    }//end WelcomeFrame

}//end class
