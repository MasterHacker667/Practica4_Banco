package escom.project;
import java.util.Date;

public abstract class Usuario {
    protected static long ids;
    protected long miId;
    protected String nombres;
    protected String apellidoP;
    protected String apellidoM;
    protected String direccion;
    protected Cuenta cuenta;
    protected Date anoNac;

    public Usuario(String n, String ap, String am, String dir, Date anoNac, int nip) throws IllegalAccessException {
        this.setNombre(n);
        this.setApellidoP(ap);
        this.setApellidoM(am);
        this.setDireccion(dir);
        this.setAnoNac(anoNac);
        ids++;
        this.miId = ids;
        long multiplicador = 1123581321L;
        this.setCuenta(new Cuenta(0, nip, (miId * multiplicador) % 10000000000L));
    }
    // --- GETTERS ---
    public long getMiId() {
        return this.miId;
    }

    public String getNombre() {
        return this.nombres;
    }

    public String getApellidoP() {
        return this.apellidoP;
    }

    public String getApellidoM() {
        return this.apellidoM;
    }

    public String getDireccion() {
        return this.direccion;
    }

    public Cuenta getCuenta() {
        return this.cuenta;
    }

    public Date getAnoNac() {
        return this.anoNac;
    }

    // --- SETTERS ---
    public void setNombre(String n) {
        this.nombres = n;
    }

    public void setApellidoP(String a) {
        this.apellidoP = a;
    }

    public void setApellidoM(String a) {
        this.apellidoM = a;
    }

    public void setDireccion(String d) {
        this.direccion = d;
    }

    public void setCuenta(Cuenta c) {
        this.cuenta = c;
    }

    public void setAnoNac(Date n) {
        this.anoNac = n;
    }

    @Override
    public abstract String toString();
}
