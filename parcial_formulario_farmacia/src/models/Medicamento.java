/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package models;

/**
 *
 * @author ElThomy
 */

public class Medicamento extends ProductoFarmaceutico {
    
    private static final long serialVersionUID = 1L;
    private boolean requiereReceta;

    public Medicamento(String nombreComercial, String dosis,String vencimiento, boolean requiereReceta) {
        super(nombreComercial, dosis, vencimiento);
        this.requiereReceta = requiereReceta;
    }

    public boolean isRequiereReceta() { return requiereReceta; }
    public void setRequiereReceta(boolean requiereReceta) { this.requiereReceta = requiereReceta; }

    @Override
    public String getTipoYDetalle() {
        String receta = this.requiereReceta ? "Sí" : "No";
        return "Medicamento (Receta: " + receta + ")";
    }
}
