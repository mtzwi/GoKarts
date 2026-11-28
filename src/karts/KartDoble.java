package karts;

public class KartDoble extends Kart {
    private static final int TARIFA_DOBLE = 500;

    public KartDoble(int numero) {
        super(numero);
    }

    @Override
    public String getTipo() {
        return "DOBLE";
    }

    @Override
    public int getTarifaPorHora() {
        return TARIFA_DOBLE;
    }
}
