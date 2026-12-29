/*Libro: Como Programar en Java Septima Edición
 *Autor(es): Paul J. Deitel y Harvey M. Deitel. 
 *Capitulo 2: Introducción a las aplicaciones en Java
 *01.-Primer programa en Java (pag. 36): Imprime un texto en pantalla en consola con Spring, sin IDE        
*/

package welcome.controller;

public class WelcomeController{
    
    private String message;
    
    public void setMessage(String message){
            this.message=message;
    }


    public void getMessage(){
        System.out.println(message);
    }

}//end WelcomeController
