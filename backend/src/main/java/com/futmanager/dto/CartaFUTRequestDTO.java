package com.futmanager.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class CartaFUTRequestDTO {

    @NotBlank
    private String rareza;

    @NotBlank
    private String colorVisual;

    @Min(1)
    @Max(99)
    private int valoracion;

    @NotBlank
    private String estiloCarta;

    @NotNull
    private Long jugadorId;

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
}
