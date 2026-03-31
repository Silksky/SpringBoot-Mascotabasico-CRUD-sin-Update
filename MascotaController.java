package com.duocuc.mascota.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.duocuc.mascota.service.MascotaService;
import com.duocuc.mascota.model.Mascota;

@RestController
@RequestMapping("/api/v1/mascotas")
public class MascotaController {

    @Autowired
    private MascotaService mascotaService;

    @PostMapping
    public void agregarCliente(@RequestBody Mascota masc){
        mascotaService.agregarMascota(masc);
    }

    @GetMapping
    public List<Mascota> mostrarMascotas(){
        return mascotaService.mostrarMascotas();
    }

    @DeleteMapping("/{idMascota}")
    public void eliminarCliente(@PathVariable int idMascota){
        mascotaService.eliminarMascota(idMascota);

    }

    @GetMapping("/{idMascota}")
    public Mascota buscarPorId(@PathVariable int idMascota){
        return mascotaService.buscarPorId(idMascota);
    }


}
