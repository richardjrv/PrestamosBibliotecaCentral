
package com.mycompany.prestamosblibliotecacentral;

import com.mycompany.prestamosblibliotecacentral.clases.Obra;
import com.mycompany.prestamosblibliotecacentral.enumeraciones.TipoEstado;
import com.mycompany.prestamosblibliotecacentral.enumeraciones.TipoPolitica;

public class PrestamosBlibliotecaCentral {

    public static void main(String[] args) {
        System.out.println("BIBLIOTECA CENTRAL");
        System.out.println(" ");
        System.out.println("---BIENVENIDOS---");
        System.out.println("");
        // objeto 
        //objeto obraUno
        Obra obraUno = new Obra ("Caperuzita", "Hermanos grin", 34345, TipoPolitica.ESTANDAR, TipoEstado.DISPONIBLE);
        obraUno.imprimirDetalles();
        System.out.println("");
        // obra dos
        Obra obraTres = new Obra ("Frankenstei", "Guillermo del Toro", 202511, TipoPolitica.PRIORITARIA, TipoEstado.DISPONIBLE);
        obraTres.imprimirDetalles();
        System.out.println("");
        // objeto TRES
        Obra obraDos = new Obra ("Los Tres Cerditos", "Johan L", 223987, TipoPolitica.PRIORITARIA, TipoEstado.PRESTADO);
        obraDos.imprimirDetalles();
        System.out.println("");
        System.out.println("GRACIAS POR SU VISITA");
    }
}
