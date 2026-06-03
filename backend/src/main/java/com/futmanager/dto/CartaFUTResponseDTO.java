package com.futmanager.dto;

public class CartaFUTResponseDTO {

    private Long id;
    private String rareza;
    private String colorVisual;
    private int valoracion;
    private String estiloCarta;
    private Long jugadorId;
    private String jugadorNombre;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getRareza() {
        return rareza;
    }

    public void setRareza(String rareza) {
        this.rareza = rareza;
    }

    public String getColorVisual() {
        return colorVisual;
    }

    public void setColorVisual(String colorVisual) {
        this.colorVisual = colorVisual;
    }

    public int getValoracion() {
        return valoracion;
    }

    public void setValoracion(int valoracion) {
        this.valoracion = valoracion;
    }

    public String getEstiloCarta() {
        return estiloCarta;
    }

    public void setEstiloCarta(String estiloCarta) {
        this.estiloCarta = estiloCarta;
    }

    public Long getJugadorId() {
        return jugadorId;
    }

    public void setJugadorId(Long jugadorId) {
        this.jugadorId = jugadorId;
    }

    public String getJugadorNombre() {
        return jugadorNombre;
    }

    public void setJugadorNombre(String jugadorNombre) {
        this.jugadorNombre = jugadorNombre;
    }
}
