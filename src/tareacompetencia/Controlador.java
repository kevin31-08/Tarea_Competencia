
package tareacompetencia;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

//@author USER

public class Controlador {
    private VistaVentana ventana;
    private ModeloHilo hilo1;
    private ModeloHilo hilo2;
    
    public static ModeloPelota pelota1 = new ModeloPelota(50, 60); 
    public static ModeloPelota pelota2 = new ModeloPelota(50, 170);

    public Controlador(VistaVentana ventana) {
        this.ventana = ventana;
        ventana.getBtnIniciar().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                hilo1 = new ModeloHilo(1000, ventana.getLienzo(), pelota1);
                hilo2 = new ModeloHilo(1000, ventana.getLienzo(), pelota2);

                hilo1.start();
                hilo2.start();
            }
        });
        
        ventana.getBtnCambiar1().addActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e) {
                int nuevoTiempoDormir = Integer.parseInt(ventana.getTxtSleep1().getText());
                hilo1.setSleep(nuevoTiempoDormir);
            }
            
        });
        
        ventana.getBtnCambiar2().addActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e) {
                int nuevoTiempoDormir = Integer.parseInt(ventana.getTxtSleep2().getText());
                hilo2.setSleep(nuevoTiempoDormir);
            }
        
            
        });
        
        ventana.getBtnPausa1().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                hilo1.pausar();
            }
        });
        
        ventana.getBtPausa2().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                hilo2.pausar();
            }
        });
    }
    
    
}
