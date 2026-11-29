package rentas;

import karts.Kart;

public class DetalleKart{
    private Kart kart;
    private int horas;

    public DetalleKart(Kart kart, int horas){
        if(kart == null){
            throw new IllegalArgumentException("El kart no puede ser nulo");
        }
        if(horas <=0) {
            throw new IllegalArgumentException("Las horas deben ser mayores que cero");
        }
        this.kart = kart;
        this.horas = horas;
    }

    public Kart getKart(){
        return kart;
    }
    public int getHoras(){
        return horas;
    }
    public int calcularCosto(){
        return kart.calcularCosto(horas);
    }
}
