package rentas;

import usuarios.Usuario;
import karts.Kart;

import java.util.ArrayList;

public class Renta implements DatosRecibo{
    private final Usuario usuario;
    private final ArrayList<DetalleKart> detallesKarts;
    private boolean iniciada; //Los karts estan siendo ocupados por el ususario
    private boolean finalizada;

    public Renta (Usuario usuario){
        if(usuario == null){
            throw new IllegalArgumentException("El usuario no puede ser nulo");
        }
        this.usuario = usuario;
        this.detallesKarts = new ArrayList <> ();
        this.iniciada = false;
        this.finalizada = false;
    }
    public void agregarKartRenta(Kart kart, int horas){
        if(iniciada || finalizada){
            throw new IllegalArgumentException("No podemos modificar la renta donde un kart este en uso o ya fue finalizada");

        }
        if(kart ==null){
            throw new IllegalArgumentException("El kart no puede ser nulo");
        }
        if(horas<= 0){
            throw new IllegalArgumentException("Las horas deben ser mayores que cero");
        }
        if(detallesKarts.size()>= 3){
            throw new IllegalArgumentException("Una renta no puede mas de tres karts");
        }
        if(!usuario.puedeRentarHoras(horas)){
            throw new IllegalArgumentException("Las horas superan el limite permitido por el usuario");
        }
        if(kart.getEstado()){
            throw new IllegalStateException("El kart" + kart.getNumero() + " se encuentra ocupado");
        }
        for(int i=0; i<detallesKarts.size(); i++){
            if(detallesKarts.get(i).getKart().getNumero() == kart.getNumero()){
                throw new IllegalArgumentException("El kart ya se encuntra en la renta");
            }
        }
        DetalleKart detalle = new DetalleKart(kart, horas);
        detallesKarts.add(detalle);
    }
    void iniciar(){
        if(finalizada){
            throw new
             IllegalArgumentException("No se puede iniciar una renta finalizada");
        }
        if(iniciada){
            throw new
            IllegalStateException("La renta ya se encuntra iniciada");
        }
        if(detallesKarts.isEmpty()){
            throw new IllegalStateException("Una renta debe conterner al menos un kart");
        }
     for(int i=0; i<detallesKarts.size(); i++){
        if(detallesKarts.get(i).getKart().getEstado()){
            throw new IllegalArgumentException("El kart "+ detallesKarts.get(i).getKart().getNumero() + " se encuentra ocupado");
            }
         }
        for(int i=0; i< detallesKarts.size(); i++){
            detallesKarts.get(i).getKart().cambiarEstado(true);
        } 

        iniciada = true;
    }
    @Override
    public Usuario getUsuario(){
        return usuario;
    }
    @Override 
    public ArrayList<DetalleKart> getDetalles(){
        return new ArrayList<>(detallesKarts);
    }
    @Override 
    public double calcularSubtotal(){
        double subtotal = 0;
        for(int i=0; i<detallesKarts.size(); i++){
            subtotal += detallesKarts.get(i).calcularCosto();
        }
        return subtotal;
    }
    @Override 
    public double calcularDescuento(){
        return usuario.calcularDescuento(calcularSubtotal());
    }
    @Override 
    public double calcularTotal(){
        return usuario.calcularTotalFinal(calcularSubtotal());
    }

    public boolean estaFinalizada(){
        return finalizada;
    }

    void finalizar(){
        if(finalizada){
            throw new IllegalStateException
            ("La renta ya se encuentra finalizada");
        }
        if(!iniciada){
            throw new IllegalStateException
            ("La renta no se encuentra iniciada");
        }
        for(int i=0; i<detallesKarts.size(); i++){
            detallesKarts.get(i).getKart().cambiarEstado(false);
        }
        finalizada = true;
    }

}
