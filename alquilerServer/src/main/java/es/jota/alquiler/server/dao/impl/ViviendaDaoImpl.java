package es.jota.alquiler.server.dao.impl;

import org.springframework.stereotype.Repository;

import es.jota.alquiler.server.dao.ViviendaDao;
import es.jota.alquiler.server.entity.Vivienda;

@Repository
public class ViviendaDaoImpl extends GenericDaoImpl<Vivienda, Long> implements ViviendaDao {
}