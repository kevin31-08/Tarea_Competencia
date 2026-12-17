
package tareacompetencia;

//@author USER

import java.lang.System.Logger.Level;


public class ModeloHilo extends Thread{
    
    private int sleep; 
    private VistaLienzo lienzo; 
    private ModeloPelota pelota; 
    private boolean pausa = false;

    public ModeloHilo(int sleep, VistaLienzo lienzo, ModeloPelota pelota) {
        this.sleep= sleep; 
        this.lienzo = lienzo; 
        this.pelota =pelota; 
    }
    public synchronized void pausar(){
        pausa = true;
    }
    
    
    @Override
    public void run(){
        while (pelota.getPosicionX()<700){
            try{
                synchronized (this) {
                    while(pausa){
                        wait();
                    }
                }
                System.out.println("Hola");
                lienzo.repaint();
                pelota.moverPelota();
                Thread.sleep(sleep);
            }catch (InterruptedException ex){
                System.getLogger(ModeloHilo.class.getName()).log(Level.ERROR, "Hilo interrumpido", ex);
            }
        }
    }

    public void setSleep(int sleep) {
        this.sleep = sleep;
    }
    
    
}
