package karts;

public class KartAdulto extends Kart {
    private static final int TARIFA_ADULTO = 300;

    public KartAdulto(int numero) {
        super(numero);
    }

    @Override
    public String getTipo() {
        return "ADULTO";
    }

    @Override
    public int getTarifaPorHora() {
        return TARIFA_ADULTO;
    }
}
