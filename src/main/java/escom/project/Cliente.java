package escom.project;

import java.util.Date;

public class Cliente extends Usuario {
    private Ejecutivo ejecutivoAsignado;
    public Cliente(String n, String ap, String am, String dir, Date anoNac, Ejecutivo ej, int nip) throws IllegalAccessException {
        super(n, ap, am, dir, anoNac, nip);
        this.ejecutivoAsignado = ej;
    }
    @Override
    public String toString() { return this.getMiId() + "\n"+this.getNombre() +"\n" + this.getApellidoM()+"\n"+this.getApellidoP()+"\n" + this.getCuenta().getNumeroCuenta(); }

    public Ejecutivo getEjecutivoAsignado() {
        return ejecutivoAsignado;
    }

    public void setEjecutivoAsignado(Ejecutivo ejecutivoAsignado) {
        this.ejecutivoAsignado = ejecutivoAsignado;
    }
}

