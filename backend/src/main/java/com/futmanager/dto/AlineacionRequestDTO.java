package com.futmanager.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.ArrayList;
import java.util.List;

public class AlineacionRequestDTO {

    @NotNull
    private Long equipoId;

    @NotBlank
    private String nombre;

    @NotBlank
    private String formacion;

    @Valid
    private List<PosicionAlineacionRequestDTO> posiciones = new ArrayList<>();

    public Long getEquipoId() {
        return equipoId;
    }

    public void setEquipoId(Long equipoId) {
        this.equipoId = equipoId;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getFormacion() {
        return formacion;
    }

    public void setFormacion(String formacion) {
        this.formacion = formacion;
    }

    public List<PosicionAlineacionRequestDTO> getPosiciones() {
        return posiciones;
    }

    public void setPosiciones(List<PosicionAlineacionRequestDTO> posiciones) {
        this.posiciones = posiciones;
    }
}
