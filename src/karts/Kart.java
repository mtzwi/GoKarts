package karts;

public abstract class Kart {
    private final int numero;
    private boolean estado;

    protected Kart(int numero) {
        if (numero <= 0) {
            throw new IllegalArgumentException("El número de kart debe ser mayor que cero.");
        }
        this.numero = numero;
        this.estado = false;
    }

    public int getNumero() {
        return numero;
    }

    public boolean getEstado() {
        return estado;
    }

    public void cambiarEstado(boolean nuevoEstadoEnUso) {
        if (this.estado && nuevoEstadoEnUso) {
            throw new IllegalStateException("El kart #" + numero + " ya está en uso.");
        }
        this.estado = nuevoEstadoEnUso;
    }

    public int calcularCosto(int horas) {
        if (horas <= 0) {
            throw new IllegalArgumentException("Las horas de renta deben ser mayores que cero.");
        }
        return getTarifaPorHora() * horas;
    }

    public abstract String getTipo();
    public abstract int getTarifaPorHora();
}
