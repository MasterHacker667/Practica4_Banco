package escom.project;

import java.util.Date;

public class Registro {
    private Date fecha;
    private double monto;
    private long numeroCuenta;

    public Registro(Date f, double m, long no) {
        this.fecha = f;
        this.monto = m;
        this.numeroCuenta = no;
    }

    public Date getFecha() { return null; }
    public double getMonto() { return 0.0; }
    public long getNumeroCuenta() { return 0; }

    public void setFecha(Date f) {}
    public void setMonto(double m) {}
    public void setNumeroCuenta(long n) {}

    @Override
    public String toString() { return this.fecha.toString() + "\n" + this.getMonto() + "\n" + this.numeroCuenta; }
}