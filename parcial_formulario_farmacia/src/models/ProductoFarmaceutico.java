/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package models;

/**
 *
 * @author ElThomy
 */
import java.io.Serializable;


public abstract class ProductoFarmaceutico implements Serializable {
    
    private static final long serialVersionUID = 1L;
    private String nombreComercial;
    private String dosis;
    private String vencimiento;


    public ProductoFarmaceutico(String nombreComercial,String vencimiento, String dosis) {
        this.nombreComercial = nombreComercial;
        this.dosis = dosis;
        this.vencimiento = vencimiento;
       
    }

    public void setVencimiento(String vencimiento) {
        this.vencimiento = vencimiento;
    }
    public String getVencimiento() {
        return vencimiento;
    }
    public String getNombreComercial() {
        return nombreComercial; 
    }
    public void setNombreComercial(String nombreComercial) { 
        this.nombreComercial = nombreComercial; 
    }
    public String getDosis() { 
        return dosis; 
    }
    public void setDosis(String dosis) { 
        this.dosis = dosis; 
    }

      
    // esrwe es un metodo abstracto que obliga a las subclases a definir su tipo
    public abstract String getTipoYDetalle();  
    
    
    public String getDetalles() {
        return getTipoYDetalle();  
    }
}
