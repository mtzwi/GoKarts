package karts;

public class KartInfantil extends Kart {
    private static final int TARIFA_INFANTIL = 200;

    public KartInfantil(int numero) {
        super(numero);
    }

    @Override
    public String getTipo() {
        return "INFANTIL";
    }

    @Override
    public int getTarifaPorHora() {
        return TARIFA_INFANTIL;
    }
}
