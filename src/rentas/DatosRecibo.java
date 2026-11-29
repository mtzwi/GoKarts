package rentas;

import usuarios.Usuario;
import java.util.ArrayList;
public interface DatosRecibo{

    Usuario getUsuario();

    ArrayList<DetalleKart> getDetalles();

    double calcularSubtotal();

    double calcularDescuento();

    double calcularTotal();

}
