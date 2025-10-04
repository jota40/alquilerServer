package es.jota.alquiler.server.dao.impl;

import org.springframework.stereotype.Repository;

import es.jota.alquiler.server.dao.EstadoDao;
import es.jota.alquiler.server.entity.Estado;

@Repository
public class EstadoDaoImpl extends GenericDaoImpl<Estado, Integer> implements EstadoDao {

}