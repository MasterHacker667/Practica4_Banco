package escom.project;

import java.util.ArrayList;

public class Banco {
    private ArrayList<Sucursal> sucursales;

    public Banco(){
        this.sucursales = new ArrayList<>();
    }
    public ArrayList<Sucursal> getSucursales() {
        return this.sucursales;
    }
    public void setSucursales(ArrayList<Sucursal> s) {
        this.sucursales = s;
    }
    public void agregarSucursal(Sucursal s) {
        this.sucursales.add(s);
    }
}