/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author Biblioteca MVC
 */
public class Empleado {
    
    //Atributos
    private int idEmpleado;
    private String nombre;
    private String apellido;
    private String puesto;
    private String departamento;
    
    //Constructor vacío
    public Empleado(){}
    
    //Métodos get() y set()

    public int getIdEmpleado() {
        return idEmpleado;
    }

    public void setIdEmpleado(int idEmpleado) {
        this.idEmpleado = idEmpleado;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public String getPuesto() {
        return puesto;
    }

    public void setPuesto(String puesto) {
        this.puesto = puesto;
    }

    public String getDepartamento() {
        return departamento;
    }

    public void setDepartamento(String departamento) {
        this.departamento = departamento;
    }
    
    //Metodo que permite mostrar la información deseada en el JComboBox
    @Override
    public String toString(){
        return "ID: "+this.idEmpleado+" - Nombre: "+this.nombre+" "+this.apellido+" - "+this.puesto;
    }
}
