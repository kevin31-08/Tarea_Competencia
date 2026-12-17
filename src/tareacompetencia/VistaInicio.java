/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tareacompetencia;

/**
 *
 * @author aplaza
 */
public class VistaInicio {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) 
    {
      VistaVentana v = new VistaVentana(); 
      v.setVisible(true);
      
      new Controlador(v); 
    }    
}


