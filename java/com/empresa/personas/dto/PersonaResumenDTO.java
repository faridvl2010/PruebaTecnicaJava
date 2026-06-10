package com.empresa.personas.dto;

public class PersonaResumenDTO {

    private String tipoDocumento;
    private long cantidad;
    private String estado;
    private double salarioPromedio;

    public PersonaResumenDTO() {
    }

    public PersonaResumenDTO(String tipoDocumento, long cantidad, String estado, double salarioPromedio) {
        this.tipoDocumento = tipoDocumento;
        this.cantidad = cantidad;
        this.estado = estado;
        this.salarioPromedio = salarioPromedio;
    }

    public String getTipoDocumento() {
        return tipoDocumento;
    }

    public void setTipoDocumento(String tipoDocumento) {
        this.tipoDocumento = tipoDocumento;
    }

    public long getCantidad() {
        return cantidad;
    }

    public void setCantidad(long cantidad) {
        this.cantidad = cantidad;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public double getSalarioPromedio() {
        return salarioPromedio;
    }

    public void setSalarioPromedio(double salarioPromedio) {
        this.salarioPromedio = salarioPromedio;
    }
}
