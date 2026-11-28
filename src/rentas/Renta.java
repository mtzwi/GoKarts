package rentas;

import usuarios.Usuario;
import karts.Kart;

import java.Util.ArrayList;

public class Renta implements DatosRecibo{
    private final Usuario usuario;
    private final ArrayList<DetalleKart> detallesKarts;
    private boolean finalizada;

    Renta (Usuario usuario){
        if(usuario == null){
            throw new IllegalArgumentException("El usuario no puede ser nulo");
        }
        this.usuario = usuario;
        this.detallesKarts = new ArrayList <> ();
        this.finalizada = false;
    }
    void agregarKartRenta(Kart kart, int horas){
        DetalleKart detalle = new DetalleKart(kart, horas);
        if(detallesKarts.size() >= 3){
            throw new IllegalArgumentException("Una renta no puede contener mas de tres karts");
        }
        if(!usuario.puedeRentarHoras(horas)){
            throw new IllegalArgumentException("Las horas superan el limite permitido por el usuario");
        }
    }

}