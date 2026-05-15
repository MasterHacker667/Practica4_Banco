package escom.project;

import java.util.Date;

public class Ejecutivo extends Usuario {

    public Ejecutivo(String n, String ap, String am, String dir, Date anoNac, int nip) throws IllegalAccessException {
        super(n, ap, am, dir, anoNac, nip);
    }

    @Override
    public String toString() { return this.getMiId() + "\n"+this.getNombre() +"\n" + this.getApellidoM()+"\n"+this.getApellidoP()+"\n" + this.getCuenta().getNumeroCuenta(); }

}