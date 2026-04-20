package com.mxApiResComedor.repository;

import org.springframework.data.repository.CrudRepository;

import com.mxApiResComedor.entity.Mesero;

public interface MeseroRepository extends CrudRepository<Mesero, Integer> {

    public Mesero findByNombreAndAppAndApm(String nombre, String app, String apm);
}