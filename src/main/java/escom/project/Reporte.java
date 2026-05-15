package escom.project;

public class Reporte {
    private static long id;
    private long miId;
    private String content;

    public Reporte(String con) {
        this.content = con;
        id++; // El static
        this.miId = id; // El de la instancia
    }

    @Override
    public String toString() { return this.getMiId() + "\n" + this.content; }

    public long getMiId() {
        return miId;
    }

    private void setMiId(long miId) {
        this.miId = miId;
    }
}