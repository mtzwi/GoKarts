package karts;

public abstract class Kart {
    private final int numero;
    private boolean enUso;

    protected Kart(int numero) {
        if (numero <= 0) {
            throw new IllegalArgumentException("El número de kart debe ser mayor que cero.");
        }
        this.numero = numero;
        this.enUso = false;
    }

    public int getNumero() {
        return numero;
    }

    public boolean isEnUso() {
        return enUso;
    }

    public void cambiarEstado(boolean nuevoEstadoEnUso) {
        if (this.enUso && nuevoEstadoEnUso) {
            throw new IllegalStateException("El kart #" + numero + " ya está en uso.");
        }
        this.enUso = nuevoEstadoEnUso;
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
