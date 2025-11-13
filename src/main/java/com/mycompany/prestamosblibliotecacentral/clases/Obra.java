
package com.mycompany.prestamosblibliotecacentral.clases;

import com.mycompany.prestamosblibliotecacentral.enumeraciones.TipoEstado;
import com.mycompany.prestamosblibliotecacentral.enumeraciones.TipoPolitica;


public class Obra {
    // atributos
    public String titulo;
    public String autor;
    public int ISBN;
    public TipoPolitica tipoPolitica;
    public TipoEstado tipoEstado;
    

    // constructor

    public Obra(String titulo, String autor, int ISBN, TipoPolitica tipoPolitica, TipoEstado tipoEstado) {
        this.titulo = titulo;
        this.autor = autor;
        this.ISBN = ISBN;
        this.tipoPolitica = tipoPolitica;
        this.tipoEstado = tipoEstado;
    }

    // metodos
    public boolean comprobacionPrestamos(){
        
        return true;
    }
    public int calcularDiasPrestamo(int nivelDemanda){
        
        
        return 0;
    }
    public void registrarPrestamo(){
        
    }
    public void imprimirDetalles(){
        System.out.println("TITULO :               "+this.titulo);
        System.out.println("AUTOR :                "+this.autor);
        System.out.println("ISBN :                 "+this.ISBN);
        System.out.println("Tipo politica aplicada:"+this.tipoPolitica);
        System.out.println("Tipo de estado :       "+this.tipoEstado);
       
    }
}
