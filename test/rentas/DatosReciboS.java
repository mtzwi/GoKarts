package rentas;

import usuarios.*;
import karts.*;

import java.util.ArrayList;

public class DatosReciboS implements  DatosRecibo{
    Usuario usuario;
    ArrayList<DetalleKart> detalles;
    public DatosReciboS(){
        RegistroUsuarios registro = new RegistroUsuarios();
        usuario = registro.registrarSocio("01", "Pedro");
        detalles = new ArrayList<>();
        detalles.add(new DetalleKart(new KartInfantil(1), 2));
        detalles.add(new DetalleKart(new KartInfantil(2), 1));

    }
      @Override
    public Usuario getUsuario(){
        return usuario;
    }

    @Override
    public ArrayList<DetalleKart> getDetalles(){
        return new ArrayList<>(detalles);
    }

    @Override
    public double calcularSubtotal(){
        return 700.0;
    }

    @Override
    public double calcularDescuento(){
        return 70.0;
    }

    @Override
    public double calcularTotal(){
        return 630.0;
    }
    
}
