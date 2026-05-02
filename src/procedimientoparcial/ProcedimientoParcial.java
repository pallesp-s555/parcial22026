/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package procedimientoparcial;

import CRUDs.CrudCitaMedica;
import POJOs.CitaMedica;

/**
 *
 * @author Jorge
 */
public class ProcedimientoParcial {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
            CitaMedica citamedica = new CitaMedica();

   citamedica.setNombre99("prueba");
    citamedica.setEstado99(true);
   citamedica.setDireccion99("6av");
   citamedica.setPuesto99("cordinador");

CrudCitaMedica crudCitaMedica = new CrudCitaMedica();
crudCitaMedica.guardar(citamedica);
       
    }
    }
    

