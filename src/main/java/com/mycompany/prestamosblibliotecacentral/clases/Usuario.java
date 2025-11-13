
package com.mycompany.prestamosblibliotecacentral.clases;


public class Usuario {
    // atributos
    public String nombre;
    public String entidad;
    //constructor

    public Usuario(String entidad) {
        this.entidad = entidad;
    }
    // metodo
    public void mostrarUsuario(){
        System.out.println("el usuario es "+this.entidad);
    }
}
