package com.futmanager.dto;

public class PosicionAlineacionResponseDTO {

    private Long id;
    private String slot;
    private String posicion;
    private int x;
    private int y;
    private boolean titular;
    private Long jugadorId;
    private String jugadorNombre;
    private String jugadorPosicion;
    private Integer dorsal;
    private String fotoUrl;
    private Long cartaId;
    private String cartaRareza;
    private String cartaColorVisual;
    private Integer cartaValoracion;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getSlot() {
        return slot;
    }

    public void setSlot(String slot) {
        this.slot = slot;
    }

    public String getPosicion() {
        return posicion;
    }

    public void setPosicion(String posicion) {
        this.posicion = posicion;
    }

    public int getX() {
        return x;
    }

    public void setX(int x) {
        this.x = x;
    }

    public int getY() {
        return y;
    }

    public void setY(int y) {
        this.y = y;
    }

    public boolean isTitular() {
        return titular;
    }

    public void setTitular(boolean titular) {
        this.titular = titular;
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

    public String getJugadorPosicion() {
        return jugadorPosicion;
    }

    public void setJugadorPosicion(String jugadorPosicion) {
        this.jugadorPosicion = jugadorPosicion;
    }

    public Integer getDorsal() {
        return dorsal;
    }

    public void setDorsal(Integer dorsal) {
        this.dorsal = dorsal;
    }

    public String getFotoUrl() {
        return fotoUrl;
    }

    public void setFotoUrl(String fotoUrl) {
        this.fotoUrl = fotoUrl;
    }

    public Long getCartaId() {
        return cartaId;
    }

    public void setCartaId(Long cartaId) {
        this.cartaId = cartaId;
    }

    public String getCartaRareza() {
        return cartaRareza;
    }

    public void setCartaRareza(String cartaRareza) {
        this.cartaRareza = cartaRareza;
    }

    public String getCartaColorVisual() {
        return cartaColorVisual;
    }

    public void setCartaColorVisual(String cartaColorVisual) {
        this.cartaColorVisual = cartaColorVisual;
    }

    public Integer getCartaValoracion() {
        return cartaValoracion;
    }

    public void setCartaValoracion(Integer cartaValoracion) {
        this.cartaValoracion = cartaValoracion;
    }
}
