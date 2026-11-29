package rentas;

import java.util.ArrayList;

public class Recibo{
    
    public String generar(DatosRecibo renta){
        if(renta == null){
            throw new IllegalArgumentException("La renta no puede ser nula");
        }

        String recibo ="-------- RECIBO GO KARTS -------- \n";
        recibo += "Usuario: " + renta.getUsuario().getNombre() + "\n";
        recibo += "Tipo de usuario: " + renta.getUsuario().getTipo() + "\n";
        recibo += "\n -------- KARTS RENTADOS -------- \n";

        ArrayList<DetalleKart> detalles = renta.getDetalles();
        
        for(int i=0; i<renta.getDetalles().size(); i++){
            
            DetalleKart detalle = detalles.get(i);
            recibo += "Número de kart: " + detalle.getKart().getNumero() + "\n";
            recibo += "Tipo de kart: " + detalle.getKart().getTipo() + "\n";
            recibo += "Horas: " + detalle.getHoras() + "\n";
            recibo += "Costo: $" + detalle.calcularCosto() + "\n \n";
        }

        recibo += "------------------------------- \n";
        recibo += "Subtotal: $" + renta.calcularSubtotal() + "\n";
        recibo += "Descuento $" + renta.calcularDescuento() + "\n";
        recibo += "Total $" + renta.calcularTotal() + "\n";

        return recibo;
    }
}
