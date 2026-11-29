package rentas;

import java.util.ArrayList;

public class RegistroRenta{
    private final ArrayList<Renta> rentas = new ArrayList <> ();
    private static int contadorRentas = 0;

    public void registrarRenta(Renta renta){
        if(renta==null){
            throw new IllegalArgumentException("La renta no puede ser nula");
        }
        if(rentas.contains(renta)){
            throw new IllegalArgumentException("La renta ya se encuentra registrada");
        }
        renta.iniciar();
        rentas.add(renta);
        contadorRentas++;
    }
    
    public ArrayList<Renta> getRentas(){
        return new ArrayList<>(rentas);
    }

    public int getCantidadRentas(){
        return contadorRentas;
    }

    public void finalizarRenta(Renta renta){
         if(!rentas.contains(renta)){
            throw new IllegalArgumentException(
                "La renta no se encuentra registrada");
        }
        renta.finalizar();
    }
}
