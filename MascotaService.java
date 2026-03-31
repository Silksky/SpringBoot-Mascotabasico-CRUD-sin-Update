package com.duocuc.mascota.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.duocuc.mascota.model.Mascota;
import com.duocuc.mascota.repository.MascotaRepository;

@Service
public class MascotaService {

    @Autowired
    private MascotaRepository mascotaRepository;

    public void agregarMascota(Mascota masc){
        mascotaRepository.agregarMascota(masc);
    }

    public void eliminarMascota(int idMascota){
        mascotaRepository.eliminarMascota(idMascota);
    }

    public List<Mascota> mostrarMascotas(){
        return mascotaRepository.devolverMascotas();
    }

    public Mascota buscarPorId(int idMascota){
        return mascotaRepository.buscarPorId(idMascota);
    }
}
