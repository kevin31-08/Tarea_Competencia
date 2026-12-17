/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tareacompetencia;

/**
 *
 * @author USER
 */
public class ModeloPelota {
    
    private int posicionX,PosicionY; 

    public ModeloPelota(int posicionX, int PosicionY) {
        this.posicionX = posicionX;
        this.PosicionY = PosicionY;
    }

    public int getPosicionX() {
        return posicionX;
    }

    public int getPosicionY() {
        return PosicionY;
    }

    public void moverPelota(){
        posicionX= posicionX+20; 
    }
    
}
