/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package models;

/**
 *
 * @author ElThomy
 */
public class Suplemento extends ProductoFarmaceutico {
    
    private static final long serialVersionUID = 1L;
    private String objetivo;

    public Suplemento(String nombreComercial, String dosis,String vencimiento, String objetivo) {
        super(nombreComercial, vencimiento, dosis);
        this.objetivo = objetivo;
    }

    public String getObjetivo() { return objetivo; }
    public void setObjetivo(String objetivo) { this.objetivo = objetivo; }

    @Override
    public String getTipoYDetalle() {
        return "Suplemento (Objetivo: " + this.objetivo + ")";
    }
}
