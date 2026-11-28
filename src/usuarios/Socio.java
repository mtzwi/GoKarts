package usuarios;

class Socio extends Usuario {
    private static final String TIPO = "Socio";
    private static final int MAXIMO_HORAS = 2;
    private static final double PORCENTAJE_DESCUENTO = 0.10;

    Socio(String id, String nombre) {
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
