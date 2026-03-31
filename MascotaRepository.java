package com.duocuc.mascota.repository;
import java.util.List;
import java.util.ArrayList;
import org.springframework.stereotype.Repository;
import com.duocuc.mascota.model.Mascota;


@Repository
public class MascotaRepository {


    private List<Mascota> listaMascotas = new ArrayList<>();

    public void agregarMascota(Mascota masc){
        listaMascotas.add(masc);
    }

    public List<Mascota> devolverMascotas(){
        return listaMascotas;
    }

    public void eliminarMascota(int idMascota){
        listaMascotas.removeIf(mascota -> mascota.getIdMascota() == idMascota);
    }

    public Mascota buscarPorId(int idMascota){
        for (Mascota mascota : listaMascotas){
            if(mascota.getIdMascota() == idMascota){
                return mascota;
            }
        }

        return null;
    }

}
