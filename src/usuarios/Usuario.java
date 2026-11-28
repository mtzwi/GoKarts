package usuarios;

public abstract class Usuario {
    private String id;
    private String nombre;

    protected Usuario(String id, String nombre) {
        if (id == null || id.equals("")) {
            throw new IllegalArgumentException("El id del usuario no puede estar vacío");
        }
        if (nombre == null || nombre.equals("")) {
            throw new IllegalArgumentException("El nombre del usuario no puede estar vacío");
        }
        this.id = id;
        this.nombre = nombre;
    }

    public String getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public abstract String getTipo();

    public abstract int getMaximoHoras();

    public abstract double getPorcentajeDescuento();

    public boolean puedeRentarHoras(int horas) {
        if (horas <= 0) {
            return false;
        }
        if (horas <= getMaximoHoras()) {
            return true;
        } else {
            return false;
        }
    }

    public double calcularDescuento(double costoTotal) {
        if (costoTotal < 0) {
            throw new IllegalArgumentException("El costo total no puede ser negativo");
        }
        return costoTotal * getPorcentajeDescuento();
    }

    public double calcularTotalFinal(double costoTotal) {
        double descuento = calcularDescuento(costoTotal);
        return costoTotal - descuento;
    }
}
