package rentas;

import karts.Kart;

public class KartS extends Kart{ //Doble de prueba
    // Proporciona una tarifa controlada, para mejorar la comprensión de las pruebas, por la herencia de los karts
    public KartS(int numero){
        super(numero);
    }
    @Override 
    public String getTipo(){
        return "PRUEBA";
    }
    @Override 
    public int getTarifaPorHora(){
        return 250;
    }
}
