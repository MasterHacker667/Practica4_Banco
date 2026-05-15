package escom.project;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Scanner;

public class Sucursal {
    private static long ids;
    private String ubicacion;
    private ArrayList<Ejecutivo> ejecutivos;
    private ArrayList<Cliente> clientes;
    private ArrayList<Reporte> reporte;
    private Usuario usuarioAutenticado;

    public Sucursal(Ejecutivo e, String ubicacion) {
        this.ejecutivos = new ArrayList<>();
        this.clientes = new ArrayList<>();
        this.reporte = new ArrayList<>();
        this.ubicacion = ubicacion;
        this.agregarEjecutivo(e);
        ids++;
    }

    // Getters
    public Usuario getUsuarioAutenticado() {
        return this.usuarioAutenticado;
    }
    public String getUbicacion() {
        return this.ubicacion;
    }
    public ArrayList<Ejecutivo> getEjecutivos() {
        return this.ejecutivos;
    }
    public ArrayList<Cliente> getClientes() { return this.clientes; }
    public Cliente getCliente(long miId) throws IndexOutOfBoundsException{
        if(this.clientes.isEmpty()){
            throw new IndexOutOfBoundsException("Error: No hay clientes disponibles");
        }else{
            for(Cliente a : this.getClientes()){
                if(a.getMiId() == miId){
                    return a;
                }
            }
            throw new RuntimeException("No existe el cliente con ese ID");
        }
    }
    public Reporte getReporte(long id) throws IndexOutOfBoundsException{
        if(this.reporte.isEmpty()){
            throw new ArrayIndexOutOfBoundsException("No hay clientes");
        }else{
            for (Reporte a : this.reporte){
                if(a.getMiId() == id){
                    return a;
                }
            }
            throw new RuntimeException("No existe ese reporte");
        }
    }

    // Setters
    public void setUbicacion(String u) {
        this.ubicacion = u;
    }
    public void setEjecutivos(ArrayList<Ejecutivo> e) {
        this.ejecutivos = e;
    }
    public void setClientes(ArrayList<Cliente> c) {
        this.clientes = c;
    }
    public void setReporte(String s) {
        this.reporte.add(new Reporte(s));
    }

    // Lógica
    public void agregarEjecutivo(Ejecutivo e) {
        this.ejecutivos.add(e);
    }
    public void agregarCliente(Cliente c) {
        this.clientes.add(c);
    }
    public boolean autenticarEjecutivo() {
        Scanner leer = new Scanner(System.in);
        System.out.println("=== Autenticar Ejecutivo ===");

        System.out.print("Ingrese su NIP: ");
        int nombres = Integer.parseInt(leer.nextLine());

        /*System.out.print("Ingrese Apellido Paterno: ");
        String apP = leer.nextLine();

        System.out.print("Ingrese Apellido Materno: ");
        String apM = leer.nextLine();

        System.out.print("Ingrese Dirección: ");
        String dir = leer.nextLine();

        System.out.print("Ingrese Año de nacimiento: ");
        String ano = leer.nextLine();*/

        try{
            /*SimpleDateFormat formatoAno = new SimpleDateFormat("yyyy");
            Date fechaNacimiento = formatoAno.parse(ano);
            this.agregarEjecutivo(new Ejecutivo(nombres, apP, apM, dir, fechaNacimiento));*/
            for(Ejecutivo a : this.getEjecutivos()){
                if(a.getCuenta().getNip() == nombres){
                    this.usuarioAutenticado = a;
                    return true;
                }
            }
            throw new RuntimeException("No existe este ejecutivo");
        } catch (Exception e) {
            throw new RuntimeException(e);
            //return false;
        }

    }
    public boolean autenticarCliente() {
        Scanner leer = new Scanner(System.in);
        System.out.println("=== Autenticar Ejecutivo ===");

        System.out.print("Ingrese su NIP: ");
        int nombres = Integer.parseInt(leer.nextLine());

        /*System.out.print("Ingrese Apellido Paterno: ");
        String apP = leer.nextLine();

        System.out.print("Ingrese Apellido Materno: ");
        String apM = leer.nextLine();

        System.out.print("Ingrese Dirección: ");
        String dir = leer.nextLine();

        System.out.print("Ingrese Año de nacimiento: ");
        String ano = leer.nextLine();*/

        try{
            /*SimpleDateFormat formatoAno = new SimpleDateFormat("yyyy");
            Date fechaNacimiento = formatoAno.parse(ano);
            this.agregarEjecutivo(new Ejecutivo(nombres, apP, apM, dir, fechaNacimiento));*/
            for(Cliente a : this.getClientes()){
                if(a.getCuenta().getNip() == nombres){
                    this.usuarioAutenticado = a;
                    return true;
                }
            }
            throw new RuntimeException("No existe este ejecutivo");
        } catch (Exception e) {
            throw new RuntimeException(e);
            //return false;
        }

    }

    // Operaciones de Ejecutivo
    public boolean actualizarDatosCliente(String n, String ap, String am, long id) throws RuntimeException{
        if(usuarioAutenticado instanceof Ejecutivo) {
            Cliente a = this.getCliente(id);
            a.setNombre(n);
            a.setApellidoP(ap);
            a.setApellidoM(am);
            return true;
        }else{
            throw new RuntimeException("Acceso no Autorizado");
        }
    }
    public boolean actualizarDatosCliente(String direccion, long id) throws RuntimeException{
        if(usuarioAutenticado instanceof Ejecutivo) {
            Cliente a = this.getCliente(id);
            a.setDireccion(direccion);
            return true;
        }else{
            throw new RuntimeException("Acceso no Autorizado");
        }
    }
    public boolean eliminarCliente(long idC) throws IndexOutOfBoundsException{
        if(usuarioAutenticado instanceof Ejecutivo) {
            try {
                Cliente a = this.getCliente(idC);
                this.clientes.remove(a);
            } catch (IndexOutOfBoundsException e) {
                throw e;
            }
            return true;
        }else{
            throw new RuntimeException("Acceso no autorizado");
        }
    }
    public void generarReporteClientes(String s) {
        for(Cliente a : this.getClientes()){
            if(a.getEjecutivoAsignado() == usuarioAutenticado) {
                System.out.println("id: " + a.getMiId());
                System.out.println("Nombres: " + a.getNombre());
                System.out.println("Apellidos: " + a.getApellidoP() + " " + a.getApellidoM());
                System.out.println("Numero de cuenta: " + a.getCuenta().getNumeroCuenta());
            }
        }
    }

    @Override
    public String toString() { return this.getUbicacion() + "\n" + this.usuarioAutenticado.miId; }
}