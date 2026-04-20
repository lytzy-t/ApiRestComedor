package com.mxApiResComedor.repository;

import java.util.List;

import org.springframework.data.repository.CrudRepository;

import com.mxApiResComedor.entity.Mesas;

public interface MesasRepository extends CrudRepository<Mesas, Integer> {

    public Mesas findByNumMesa(Integer numMesa);

    public List<Mesas> findByMeseroId(Integer id);
}