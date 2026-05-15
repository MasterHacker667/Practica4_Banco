package escom.project;

import java.util.ArrayList;
import java.util.Date;

public class Cuenta {
    private long numeroCuenta;
    private boolean tipo; //true para premier, false para estandar
    private double monto;
    private long nip;
    private ArrayList<Registro> registrosRetiros;
    private ArrayList<Registro> registrosAbonos;

    public Cuenta(double monto, int nip, long noCuenta) throws IllegalAccessException{
        this.registrosRetiros = new ArrayList<>();
        this.registrosAbonos = new ArrayList<>();
        this.setMonto(0);
        this.tipo = this.getMonto() > 100000;
        this.numeroCuenta = noCuenta;

        if((nip / 1000) < 1){
            //El nip no es valido
            throw new IllegalAccessException("El nip ingresado no es valido");
        }
        this.setNip(nip);
    }

    // Getters
    public long getNumeroCuenta() { return this.numeroCuenta; }
    public boolean getTipo() { return this.tipo; }
    public double getMonto() { return this.monto; }
    public long getNip() { return this.nip; }
    public ArrayList<Registro> getRegistrosRetiros() { return this.registrosRetiros; }
    public ArrayList<Registro> getRegistrosAbonos() { return this.registrosAbonos; }

    // Setters
    public void setTipo(boolean t) {
        this.tipo = t;
    }

    public void setMonto(double m) {
        this.monto = m;
    }
    public void setNip(long n) {
        this.nip = n;
    }

    // Lógica
    private void registrarAbono(Registro r){
        this.registrosAbonos.add(r);
    }
    private void registrarRetiro(Registro r){
        this.registrosRetiros.add(r);
    }
    public void hacerRetiro(double mont) throws IllegalAccessError{
        if(mont > this.getMonto()){
            throw new IllegalAccessError("No puedes hacer un retiro mas alto que tu monto actual que es de $" + this.getMonto());
        }else{
            this.setMonto(this.getMonto() - mont);
            this.setTipo(this.getMonto() > 100000);
            Date fecha = new Date();
            this.generarReporteMov(fecha, mont, this.getNumeroCuenta(), false);
        }
    }
    public void hacerDeposito(double mont) {
        this.setMonto(this.getMonto() + mont);
        this.setTipo(this.getMonto() > 100000);
        Date fecha = new Date();
        this.generarReporteMov(fecha, mont, this.getNumeroCuenta(), true);
    }
    public void generarReporteMov(Date fecha, double monto, long numeroCuenta, boolean tipoMov) {
        if(tipoMov){
            //Abono
            this.registrarAbono(new Registro(fecha, monto, numeroCuenta));
        }else {
            //Retiro
            this.registrarRetiro(new Registro(fecha, monto * -1, numeroCuenta));
        }
    }

    @Override
    public String toString() { return this.getNumeroCuenta() + "\n"+this.getTipo()+"\n"+this.getMonto(); }
}