package usuarios;

class Visitante extends Usuario {
    private static final String TIPO = "Visitante";
    private static final int MAXIMO_HORAS = 1;
    private static final double PORCENTAJE_DESCUENTO = 0.0;

    Visitante(String id, String nombre) {
        super(id, nombre);
    }

    @Override
    public String getTipo() {
        return TIPO;
    }

    @Override
    public int getMaximoHoras() {
        return MAXIMO_HORAS;
    }

    @Override
    public double getPorcentajeDescuento() {
        return PORCENTAJE_DESCUENTO;
    }
}
