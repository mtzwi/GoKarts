package karts;

import java.util.ArrayList;

public class RegistroKarts {
    private final ArrayList <Kart> karts = new ArrayList<>();

    public void registrarKart(Kart kart){
        if(kart == null){
            throw new IllegalArgumentException("El kart no puede ser nulo");
        }
        if(buscarPorNumero(kart.getNumero())!= null){
            throw new IllegalArgumentException("Ya existe un kart con ese número");
        }
        karts.add(kart);
    }
    public Kart buscarPorNumero(int numero){
        for(int i=0; i<karts.size(); i++){
            if(karts.get(i).getNumero() == numero){
                return karts.get(i);
            }
        }
        return null;
    }

    public ArrayList<Kart> obtenerDisponibles(){
        ArrayList<Kart> disponibles = new ArrayList<>();

        for(int i=0; i<karts.size(); i++){
            if(!karts.get(i).getEstado()){
                disponibles.add(karts.get(i));
            }
        }

        return disponibles;
    }

    public int getCantidadKarts(){
        return karts.size();
    }

    public ArrayList<Kart> obtenerTodos(){
        return new ArrayList<>(karts);
    }

}
