package com.mxApiResComedor.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.mxApiResComedor.entity.Mesas;
import com.mxApiResComedor.entity.Mesero;
import com.mxApiResComedor.repository.MesasRepository;
import com.mxApiResComedor.repository.MeseroRepository;

@Service
public class MeseroServImp {

    @Autowired
    MeseroRepository meseroRepository;

    @Autowired
    MesasRepository mesasRepository;

    @Transactional(readOnly = true)
    public List<Mesero> listar() {
        return (List<Mesero>) meseroRepository.findAll();
    }

    @Transactional
    public String guardar(Mesero mesero) {
        Mesero meseroEncXid = meseroRepository.findById(mesero.getId()).orElse(null);

        Mesero meseroEncXnombreCompleto = meseroRepository.findByNombreAndAppAndApm(
                mesero.getNombre(),
                mesero.getApp(),
                mesero.getApm());

        if (meseroEncXid != null)
            return "idExiste";
        else if (meseroEncXnombreCompleto != null)
            return "nombreCompletoExiste";
        else {
            meseroRepository.save(mesero);
            return "guardado";
        }
    }

    @Transactional(readOnly = true)
    public Mesero buscar(Integer id) {
        return meseroRepository.findById(id).orElse(null);
    }

    @Transactional
    public String editar(Mesero mesero) {
        Mesero meseroEnc = meseroRepository.findById(mesero.getId()).orElse(null);

        if (meseroEnc == null)
            return "idNoExiste";
        else {
            meseroRepository.save(mesero);
            return "editado";
        }
    }

    @Transactional
    public String eliminar(Integer id) {
        Mesero meseroEnc = meseroRepository.findById(id).orElse(null);

        if (meseroEnc == null)
            return "idNoExiste";

        List<Mesas> listaMesas = mesasRepository.findByMeseroId(id);

        if (listaMesas != null && !listaMesas.isEmpty())
            return "meseroConMesas";

        meseroRepository.deleteById(id);
        return "eliminado";
    }
}