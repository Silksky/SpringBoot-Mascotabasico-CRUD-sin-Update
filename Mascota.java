package com.duocuc.mascota.model;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class Mascota {
    private String nombre;
    private int idMascota;
    private String raza;
    private String nombreDueño;
}
