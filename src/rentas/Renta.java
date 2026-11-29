package rentas;

import usuarios.Usuario;
import karts.Kart;

import java.util.ArrayList;

public class Renta implements DatosRecibo{
    private final Usuario usuario;
    private final ArrayList<DetalleKart> detallesKarts;
    private boolean finalizada;

    public Renta (Usuario usuario){
        if(usuario == null){
            throw new IllegalArgumentException("El usuario no puede ser nulo");
        }
        this.usuario = usuario;
        this.detallesKarts = new ArrayList <> ();
        this.finalizada = false;
    }
    public void agregarKartRenta(Kart kart, int horas){
        DetalleKart detalle = new DetalleKart(kart, horas);
        if(detallesKarts.size() >= 3){
            throw new IllegalArgumentException("Una renta no puede contener mas de tres karts");
        }
        if(!usuario.puedeRentarHoras(horas)){
            throw new IllegalArgumentException("Las horas superan el limite permitido por el usuario");
        }

        for(int i=0; i<detallesKarts.size(); i++){
            if(detallesKarts.get(i).getKart().getNumero() == kart.getNumero()){
                throw new IllegalArgumentException("El kart ya se encuentra en la renta");
            }
        }
        detallesKarts.add(detalle);
    }
    void iniciar(){
        if(finalizada){
            throw new IllegalArgumentException("No se puede iniciar una renta finalizada");
        }
    for(int i=0; i<detallesKarts.size(); i++){
        if(detallesKarts.get(i).getKart().getEstado()){
            throw new IllegalArgumentException("El kart "+ detallesKarts.get(i).getKart().getNumero() + " se encuentra ocupado");
        }
    }
    for(int i=0; i< detallesKarts.size(); i++){
        detallesKarts.get(i).getKart().cambiarEstado(true);
        } 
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
            throw new IllegalStateException("La renta ya se encuentra finalizada");
        }
        for(int i=0; i<detallesKarts.size(); i++){
            detallesKarts.get(i).getKart().cambiarEstado(false);
        }
        finalizada = true;
    }

}
