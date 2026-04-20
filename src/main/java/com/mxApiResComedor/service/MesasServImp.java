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
public class MesasServImp {

    @Autowired
    MesasRepository mesasRepository;

    @Autowired
    MeseroRepository meseroRepository;

    @Transactional(readOnly = true)
    public List<Mesas> listar() {
        return (List<Mesas>) mesasRepository.findAll();
    }

    @Transactional
    public String guardar(Mesas mesa) {
        Mesas mesaEncXid = mesasRepository.findById(mesa.getId()).orElse(null);
        Mesas mesaEncXnumMesa = mesasRepository.findByNumMesa(mesa.getNumMesa());
        Mesero meseroEnc = meseroRepository.findById(mesa.getMesero().getId()).orElse(null);

        if (mesaEncXid != null)
            return "idMesaExiste";
        else if (mesaEncXnumMesa != null)
            return "numMesaExiste";
        else if (meseroEnc == null)
            return "idMeseroNoExiste";
        else {
            mesasRepository.save(mesa);
            return "guardado";
        }
    }

    @Transactional(readOnly = true)
    public Mesas buscar(Integer id) {
        return mesasRepository.findById(id).orElse(null);
    }

    @Transactional
    public String editar(Mesas mesa) {
        Mesas mesaEnc = mesasRepository.findById(mesa.getId()).orElse(null);
        Mesero meseroEnc = meseroRepository.findById(mesa.getMesero().getId()).orElse(null);
        Mesas mesaNum = mesasRepository.findByNumMesa(mesa.getNumMesa());

        if (mesaEnc == null)
            return "idMesaNoExiste";
        else if (meseroEnc == null)
            return "idMeseroNoExiste";
        else if (mesaNum != null && !mesaNum.getId().equals(mesa.getId()))
            return "numMesaExiste";
        else {
            mesasRepository.save(mesa);
            return "editado";
        }
    }

    @Transactional
    public String eliminar(Integer id) {
        Mesas mesaEnc = mesasRepository.findById(id).orElse(null);

        if (mesaEnc == null)
            return "idMesaNoExiste";
        else {
            mesasRepository.deleteById(id);
            return "eliminado";
        }
    }
}