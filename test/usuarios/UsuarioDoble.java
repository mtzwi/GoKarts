package usuarios;

class UsuarioDoble extends Usuario {
    private int horas;
    private double descuento;

    UsuarioDoble(String id, String nombre, int horas, double descuento) {
        super(id, nombre);
        this.horas = horas;
        this.descuento = descuento;
    }

    @Override
    public String getTipo() {
        return "Doble";
    }

    @Override
    public int getMaximoHoras() {
        return horas;
    }

    @Override
    public double getPorcentajeDescuento() {
        return descuento;
    }
}
